import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import './App.css';

// Components
import PolizasTab from './components/PolizasTab';
import InventoryTab from './components/InventoryTab';
import CatalogTab from './components/CatalogTab';
import Navigation from './components/Navigation';

function App() {
  return (
    <Router>
      <div className="App">
        <Navigation />
        <main className="main-content">
          <Routes>
            <Route path="/" element={<PolizasTab />} />
            <Route path="/polizas" element={<PolizasTab />} />
            <Route path="/inventory" element={<InventoryTab />} />
            <Route path="/catalog" element={<CatalogTab />} />
          </Routes>
        </main>
      </div>
    </Router>
  );
}

export default App;
