import React, { useState, useEffect } from 'react';
import axios from 'axios';
import './CatalogTab.css';

const CatalogTab = () => {
  const [catalogs, setCatalogs] = useState([]);
  const [formData, setFormData] = useState({
    name: '',
    description: '',
    isActive: true
  });
  const [alert, setAlert] = useState(null);

  const API_BASE_URL = 'http://localhost:30962/api';

  useEffect(() => {
    loadCatalogs();
  }, []);

  const loadCatalogs = async () => {
    try {
      const response = await axios.get(`${API_BASE_URL}/catalogs`);
      setCatalogs(response.data);
    } catch (error) {
      showAlert('Error cargando catálogos: ' + error.message, 'error');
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
      const response = await axios.post(`${API_BASE_URL}/catalogs`, {
        ...formData,
        isActive: formData.isActive === 'true'
      });
      if (response.status === 201) {
        showAlert('Catálogo guardado exitosamente!', 'success');
        setFormData({ name: '', description: '', isActive: true });
        loadCatalogs();
      }
    } catch (error) {
      showAlert('Error guardando catálogo: ' + error.message, 'error');
    }
  };

  const handleDelete = async (id) => {
    if (!window.confirm('¿Estás seguro de eliminar este catálogo?')) {
      return;
    }
    
    try {
      await axios.delete(`${API_BASE_URL}/catalogs/${id}`);
      showAlert('Catálogo eliminado exitosamente!', 'success');
      loadCatalogs();
    } catch (error) {
      showAlert('Error eliminando catálogo: ' + error.message, 'error');
    }
  };

  return (
    <div className="catalog-tab">
      {alert && (
        <div className={`alert alert-${alert.type}`}>
          {alert.message}
        </div>
      )}
      
      <div className="form-container">
        <h2>Gestión de Catálogos (PostgreSQL)</h2>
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
                placeholder="Ingrese nombre del catálogo"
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
              <label>Estado</label>
              <select
                name="isActive"
                value={formData.isActive}
                onChange={handleInputChange}
              >
                <option value="true">Activo</option>
                <option value="false">Inactivo</option>
              </select>
            </div>
          </div>
          <div className="form-actions">
            <button type="submit" className="btn btn-primary">
              Guardar Catálogo
            </button>
            <button type="button" onClick={loadCatalogs} className="btn btn-secondary">
              Refrescar
            </button>
          </div>
        </form>
      </div>

      <div className="data-container">
        <h3>Lista de Catálogos</h3>
        <div className="data-list">
          {catalogs.length === 0 ? (
            <div className="empty-state">
              <p>No hay catálogos registrados</p>
              <p>Agrega tu primer catálogo usando el formulario</p>
            </div>
          ) : (
            catalogs.map(catalog => (
              <div key={catalog.id} className="data-item">
                <div className="item-header">
                  <h4>{catalog.name}</h4>
                  <span className={`item-status ${catalog.isActive ? 'active' : 'inactive'}`}>
                    {catalog.isActive ? 'Activo' : 'Inactivo'}
                  </span>
                </div>
                <div className="item-details">
                  <p><strong>Descripción:</strong> {catalog.description || 'Sin descripción'}</p>
                  <p><strong>Creado:</strong> {new Date(catalog.createdAt).toLocaleDateString()}</p>
                  <p><strong>Actualizado:</strong> {new Date(catalog.updatedAt).toLocaleDateString()}</p>
                </div>
                <div className="item-actions">
                  <button className="btn btn-warning btn-small">
                     Editar
                  </button>
                  <button 
                    onClick={() => handleDelete(catalog.id)} 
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

export default CatalogTab;
