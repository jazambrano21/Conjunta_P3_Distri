import React from 'react';
import { Link, useLocation } from 'react-router-dom';
import './Navigation.css';

const Navigation = () => {
  const location = useLocation();
  
  const isActive = (path) => location.pathname === path;

  return (
    <nav className="navigation">
      <div className="nav-container">
        <Link 
          to="/polizas" 
          className={`nav-item ${isActive('/polizas') ? 'active' : ''}`}
        >
          Polizas (MySQL)
        </Link>
        <Link 
          to="/inventory" 
          className={`nav-item ${isActive('/inventory') ? 'active' : ''}`}
        >
          Inventory (PostgreSQL)
        </Link>
        <Link 
          to="/catalog" 
          className={`nav-item ${isActive('/catalog') ? 'active' : ''}`}
        >
          Catalog (PostgreSQL)          
        </Link>
      </div>
    </nav>
  );
};

export default Navigation;
