import React, { useState, useEffect } from 'react';
import axios from 'axios';
import './InventoryTab.css';

const InventoryTab = () => {
  const [products, setProducts] = useState([]);
  const [formData, setFormData] = useState({
    name: '',
    description: '',
    price: '',
    quantity: ''
  });
  const [alert, setAlert] = useState(null);

  const API_BASE_URL = 'http://localhost:30961/api';

  useEffect(() => {
    loadProducts();
  }, []);

  const loadProducts = async () => {
    try {
      const response = await axios.get(`${API_BASE_URL}/products`);
      setProducts(response.data);
    } catch (error) {
      showAlert('Error cargando productos: ' + error.message, 'error');
    }
  };

  const showAlert = (message, type) => {
    setAlert({ message, type });
    setTimeout(() => setAlert(null), 3000);
  };

  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: value
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    
    try {
      const response = await axios.post(`${API_BASE_URL}/products`, {
        ...formData,
        price: parseFloat(formData.price),
        quantity: parseInt(formData.quantity)
      });
      if (response.status === 201) {
        showAlert('Producto guardado exitosamente!', 'success');
        setFormData({ name: '', description: '', price: '', quantity: '' });
        loadProducts();
      }
    } catch (error) {
      showAlert('Error guardando producto: ' + error.message, 'error');
    }
  };

  const handleDelete = async (id) => {
    if (!window.confirm('¿Estás seguro de eliminar este producto?')) {
      return;
    }
    
    try {
      await axios.delete(`${API_BASE_URL}/products/${id}`);
      showAlert('Producto eliminado exitosamente!', 'success');
      loadProducts();
    } catch (error) {
      showAlert('Error eliminando producto: ' + error.message, 'error');
    }
  };

  return (
    <div className="inventory-tab">
      {alert && (
        <div className={`alert alert-${alert.type}`}>
          {alert.message}
        </div>
      )}
      
      <div className="form-container">
        <h2>Gestión de Productos (PostgreSQL)</h2>
        <form onSubmit={handleSubmit} className="form">
          <div className="form-grid">
            <div className="form-group">
              <label>Nombre*</label>
              <input
                type="text"
                name="name"
                value={formData.name}
                onChange={handleInputChange}
                required
                placeholder="Ingrese nombre del producto"
              />
            </div>
            <div className="form-group">
              <label>Descripción</label>
              <input
                type="text"
                name="description"
                value={formData.description}
                onChange={handleInputChange}
                placeholder="Ingrese descripción"
              />
            </div>
            <div className="form-group">
              <label>Precio*</label>
              <input
                type="number"
                name="price"
                value={formData.price}
                onChange={handleInputChange}
                required
                step="0.01"
                placeholder="Ingrese precio"
              />
            </div>
            <div className="form-group">
              <label>Cantidad*</label>
              <input
                type="number"
                name="quantity"
                value={formData.quantity}
                onChange={handleInputChange}
                required
                placeholder="Ingrese cantidad"
              />
            </div>
          </div>
          <div className="form-actions">
            <button type="submit" className="btn btn-primary">
              Guardar Producto
            </button>
            <button type="button" onClick={loadProducts} className="btn btn-secondary">
              Refrescar
            </button>
          </div>
        </form>
      </div>

      <div className="data-container">
        <h3>Lista de Productos</h3>
        <div className="data-list">
          {products.length === 0 ? (
            <div className="empty-state">
              <p>No hay productos registrados</p>
              <p>Agrega tu primer producto usando el formulario</p>
            </div>
          ) : (
            products.map(product => (
              <div key={product.id} className="data-item">
                <div className="item-header">
                  <h4>{product.name}</h4>
                  <span className="item-price">${product.price}</span>
                </div>
                <div className="item-details">
                  <p><strong>Descripción:</strong> {product.description || 'Sin descripción'}</p>
                  <p><strong>Cantidad:</strong> {product.quantity}</p>
                  <p><strong>Estado:</strong> {product.isActive ? 'Activo' : 'Inactivo'}</p>
                </div>
                <div className="item-actions">
                  <button className="btn btn-warning btn-small">
                    Editar
                  </button>
                  <button 
                    onClick={() => handleDelete(product.id)} 
                    className="btn btn-danger btn-small"
                  >
                    Eliminar
                  </button>
                </div>
              </div>
            ))
          )}
        </div>
      </div>
    </div>
  );
};

export default InventoryTab;
