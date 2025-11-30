import React from 'react';
import ReactDOM from 'react-dom/client';
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom'; // ✅ Add Navigate import
import App from './App';
import Dashboard from './Dashboard';
import Flights from './pages/Flights';
import Trains from './pages/Trains';
import Buses from './pages/Buses';
import Hotels from './pages/Hotels';
import Cabs from './pages/Cabs';
import Menus from './components/Menus'; // ✅ Add Menus component import

ReactDOM.createRoot(document.getElementById('root')).render(
  <React.StrictMode>
    <BrowserRouter>
      <Routes>
        {/* Original Routes (unchanged) */}
        <Route path="/" element={<App />} />
        <Route path="/Dashboard" element={<Dashboard />} />
        <Route path="/flights" element={<Flights />} />
        <Route path="/trains" element={<Trains />} />
        <Route path="/buses" element={<Buses />} />
        <Route path="/hotels" element={<Hotels />} />
        <Route path="/cabs" element={<Cabs />} />

        {/* Additional Routes for Dynamic Modules */}
        <Route path="/home" element={<Navigate to="/module/Flights" />} /> {/* Optional: use /home for redirect */}
        <Route path="/module/:moduleName" element={<Menus />} />
      </Routes>
    </BrowserRouter>
  </React.StrictMode>
);
