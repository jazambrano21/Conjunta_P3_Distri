import React, { useState, useEffect } from 'react';
import axios from 'axios';
import './PolizasTab.css';

const PolizasTab = () => {
  const [clientes, setClientes] = useState([]);
  const [formData, setFormData] = useState({
    nombres: '',
    identificacion: '',
    email: '',
    telefono: ''
  });
  const [alert, setAlert] = useState(null);

  const API_BASE_URL = 'http://localhost:30960/api';

  useEffect(() => {
    loadClientes();
  }, []);

  const loadClientes = async () => {
    try {
      const response = await axios.get(`${API_BASE_URL}/clientes`);
      setClientes(response.data);
    } catch (error) {
      showAlert('Error cargando clientes: ' + error.message, 'error');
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
      const response = await axios.post(`${API_BASE_URL}/clientes`, formData);
      if (response.status === 201) {
        showAlert('Cliente guardado exitosamente!', 'success');
        setFormData({ nombres: '', identificacion: '', email: '', telefono: '' });
        loadClientes();
      }
    } catch (error) {
      showAlert('Error guardando cliente: ' + error.message, 'error');
    }
  };

  const handleDelete = async (id) => {
    if (!window.confirm('¿Estás seguro de eliminar este cliente?')) {
      return;
    }
    
    try {
      await axios.delete(`${API_BASE_URL}/clientes/${id}`);
      showAlert('Cliente eliminado exitosamente!', 'success');
      loadClientes();
    } catch (error) {
      showAlert('Error eliminando cliente: ' + error.message, 'error');
    }
  };

  return (
    <div className="polizas-tab">
      {alert && (
        <div className={`alert alert-${alert.type}`}>
          {alert.message}
        </div>
      )}
      
      <div className="form-container">
        <h2>Gestión de Clientes</h2>
        <form onSubmit={handleSubmit} className="form">
          <div className="form-grid">
            <div className="form-group">
              <label>Nombres*</label>
              <input
                type="text"
                name="nombres"
                value={formData.nombres}
                onChange={handleInputChange}
                required
                placeholder="Ingrese nombres completos"
              />
            </div>
            <div className="form-group">
              <label>Identificación*</label>
              <input
                type="text"
                name="identificacion"
                value={formData.identificacion}
                onChange={handleInputChange}
                required
                placeholder="Ingrese identificación"
              />
            </div>
            <div className="form-group">
              <label>Email</label>
              <input
                type="email"
                name="email"
                value={formData.email}
                onChange={handleInputChange}
                placeholder="Ingrese email"
              />
            </div>
            <div className="form-group">
              <label>Teléfono</label>
              <input
                type="text"
                name="telefono"
                value={formData.telefono}
                onChange={handleInputChange}
                placeholder="Ingrese teléfono"
              />
            </div>
          </div>
          <div className="form-actions">
            <button type="submit" className="btn btn-primary">
               Guardar Cliente
            </button>
            <button type="button" onClick={loadClientes} className="btn btn-secondary">
               Refrescar
            </button>
          </div>
        </form>
      </div>

      <div className="data-container">
        <h3> Lista de Clientes</h3>
        <div className="data-list">
          {clientes.length === 0 ? (
            <div className="empty-state">
              <p> No hay clientes registrados</p>
              <p>Agrega tu primer cliente usando el formulario</p>
            </div>
          ) : (
            clientes.map(cliente => (
              <div key={cliente.id} className="data-item">
                <div className="item-header">
                  <h4>{cliente.nombres}</h4>
                  <span className="item-id">ID: {cliente.identificacion}</span>
                </div>
                <div className="item-details">
                  <p><strong>Email:</strong> {cliente.email || 'No especificado'}</p>
                  <p><strong>Teléfono:</strong> {cliente.telefono || 'No especificado'}</p>
                </div>
                <div className="item-actions">
                  <button className="btn btn-warning btn-small">
                    Editar
                  </button>
                  <button 
                    onClick={() => handleDelete(cliente.id)} 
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

export default PolizasTab;
