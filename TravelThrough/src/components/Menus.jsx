import React, { useEffect, useState } from 'react';
import { Link, useParams } from 'react-router-dom';
import { BASEURL, callApi, getSession } from '../api';
import FlightForm from '../components/forms/FlightForm';
import TrainForm from '../components/forms/TrainForm';
import BusForm from '../components/forms/BusForm';
import HotelForm from '../components/forms/HotelForm';
import CabForm from '../components/forms/CabForm';
import './Menus.css';

const Menus = () => {
  const { moduleName } = useParams();
  const [formData, setFormData] = useState({});
  const [priceFilter, setPriceFilter] = useState(3000);
  const [results, setResults] = useState([]);
  const [userFullName, setUserFullName] = useState('');

  useEffect(() => {
    const token = getSession("CSRID");
    if (token) {
      callApi("POST", BASEURL + "users/getfullname", JSON.stringify({ csrid: token }), (res) => {
        const parts = res.split("::");
        if (parts[0] === "200") {
          setUserFullName(parts[1]);
        }
      });
    }
  }, []);

  const handleChange = (field, value) => {
    setFormData(prev => ({ ...prev, [field]: value }));
  };

  const handleSearch = () => {
    const url = `${BASEURL}api/${moduleName.toLowerCase()}/all`;
    const body = { ...formData, maxPrice: priceFilter.toString() };

    callApi("GET", url, JSON.stringify(body), (res) => {
      const data = JSON.parse(res);
      setResults(data);
    });
  };

  const renderForm = () => {
    switch (moduleName.toLowerCase()) {
      case 'flights': return <FlightForm {...formData} onChange={handleChange} />;
      case 'trains': return <TrainForm {...formData} onChange={handleChange} />;
      case 'buses': return <BusForm {...formData} onChange={handleChange} />;
      case 'hotels': return <HotelForm {...formData} onChange={handleChange} />;
      case 'cabs': return <CabForm {...formData} onChange={handleChange} />;
      default: return null;
    }
  };
  
  return (
    <div className="menus-container">
      <aside className="sidebar">
        <h2>Menu</h2>
        <ul>
          <li><Link to="/module/Flights">Flights</Link></li>
          <li><Link to="/module/Trains">Trains</Link></li>
          <li><Link to="/module/Buses">Buses</Link></li>
          <li><Link to="/module/Hotels">Hotels</Link></li>
          <li><Link to="/module/Cabs">Cabs</Link></li>
        </ul>
      </aside>

      <main className="content">
        <header className="header">
          <div className="logo">TravelThrough</div>
          <div className="user">
            {userFullName} <img src="profile.jpg" alt="profile" />
          </div>
        </header>

        <section className="search-box">
          <h1>{moduleName.toUpperCase()}</h1>
          <div className="input-row">
            {renderForm()}
          </div>
          <button className="search-button" onClick={handleSearch}>
            SEARCH {moduleName.toUpperCase()}
          </button>
        </section>

        <section className="filters">
          <label><strong>Max Price: ₹{priceFilter}</strong></label>
          <input type="range" min="100" max="5000" value={priceFilter} onChange={e => setPriceFilter(e.target.value)} />
          <button className="search-button" onClick={handleSearch}>Apply Filter</button>
        </section>

        {results.length > 0 && (
  <section className="results">
    {results.map((item, index) => {
      switch (moduleName.toLowerCase()) {
        case 'flights':
          return (
            <div className="result-card" key={index}>
              <h3>{item.airline} - ₹{item.price}</h3>
              <p>{item.source} → {item.destination}</p>
              <p>Flight No: {item.flightNumber}</p>
              <p>Departs: {item.departureTime}</p>
              <p>Arrives: {item.arrivalTime}</p>
            </div>
          );
        case 'trains':
          return (
            <div className="result-card" key={index}>
              <h3>{item.trainName} - ₹{item.price}</h3>
              <p>{item.source} → {item.destination}</p>
              <p>Train No: {item.trainNumber}</p>
              <p>Class: {item.classType}</p>
              <p>Departs: {item.departureTime}</p>
            </div>
          );
        case 'buses':
          return (
            <div className="result-card" key={index}>
              <h3>{item.busType} - ₹{item.price}</h3>
              <p>{item.source} → {item.destination}</p>
              <p>Departs: {item.departureTime}</p>
              <p>Total Seats: {item.totalSeats}</p>
            </div>
          );
        case 'hotels':
          return (
            <div className="result-card" key={index}>
              <h3>{item.hotelName} - ₹{item.pricePerNight} / night</h3>
              <p>Location: {item.location}</p>
              <p>Rating: {item.starRating}★</p>
              <p>Room Type: {item.type}</p>
            </div>
          );
        case 'cabs':
          return (
            <div className="result-card" key={index}>
              <h3>{item.cabType} - ₹{item.price}</h3>
              <p>Location: {item.location}</p>
              <p>Provider: {item.provider}</p>
            </div>
          );
        default:
          return null;
      }
    })}
  </section>
)}

      </main>
    </div>
  );
};

export default Menus;
