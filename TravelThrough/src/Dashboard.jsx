import React, { useState, useEffect } from 'react';
import './Dashboard.css';
import { useNavigate } from 'react-router-dom';
import { callApi, getSession, BASEURL } from './api';

const Dashboard = () => {
  const navigate = useNavigate();
  const [userFullName, setUserFullName] = useState('');
  const [showTripPopup, setShowTripPopup] = useState(false);
  const [showDestPopup, setShowDestPopup] = useState(false);
  const [destinations, setDestinations] = useState(['Paris', 'Tokyo']);
  const [newDestination, setNewDestination] = useState('');

  const sampleTrips = [
    {
      cities: ['New York', 'Boston', 'Chicago'],
      transport: 'Flight',
      hotel: 'Marriott Downtown',
      fare: '$850'
    },
    {
      cities: ['Los Angeles', 'San Diego'],
      transport: 'Train',
      hotel: 'Hilton Bayfront',
      fare: '$420'
    }
  ];

  useEffect(() => {
    const token = getSession('CSRID');
    if (token) {
      const requestBody = JSON.stringify({ csrid: token });
      callApi("POST", BASEURL + "users/getfullname", requestBody, (response) => {
        const [status, message] = response.split("::");
        if (status === "200") {
          setUserFullName(message);
        } else {
          setUserFullName("Unknown User");
          alert("Error: " + message);
        }
      });
    } else {
      setUserFullName("Guest");
    }
  }, []);

  const logout = () => {
    document.cookie = "CSRID=; expires=Thu, 01 Jan 1970 00:00:00 UTC; path=/;";
    window.location.replace('/');
  };

  const cardData = [
    { title: 'Book Flights', image: 'flight.jpg', path: '/module/Flights' },
    { title: 'Book Trains', image: 'trains.jpg', path: '/module/Trains' },
    { title: 'Book Buses', image: 'buses.jpg', path: '/module/Buses' },
    { title: 'Book Hotels', image: 'hotels.jpg', path: '/module/Hotels' },
    { title: 'Book Cabs', image: 'cabs.jpg', path: '/module/Cabs' },
  ];

  const footerCards = [
    { title: 'My Trips', image: 'mytrips.jpg', onClick: () => setShowTripPopup(true) },
    { title: 'My Travel Destinations', image: 'destinations.jpg', onClick: () => setShowDestPopup(true) },
  ];

  const addDestination = () => {
    if (newDestination.trim()) {
      setDestinations([...destinations, newDestination.trim()]);
      setNewDestination('');
    }
  };

  const removeDestination = (index) => {
    const updated = [...destinations];
    updated.splice(index, 1);
    setDestinations(updated);
  };

  return (
    <div className="dashboard">
      <nav className="navbar">
        <div className="logo">TravelThrough</div>
        <div className="profile">
          <span>{userFullName}</span>
          <div className="profile-icon" onClick={logout} title="Logout">
            <img src="profile.jpg" alt="Profile" />
          </div>
        </div>
      </nav>

      <div className="card-grid">
        {cardData.map((card, index) => (
          <div key={index} className="card" onClick={() => navigate(card.path)}>
            <img src={card.image} alt={card.title} className="card-img" />
            <div className="card-title">{card.title}</div>
          </div>
        ))}
      </div>

      <div className="footer-grid">
        {footerCards.map((card, index) => (
          <div
            key={index}
            className="footer-card"
            onClick={card.onClick ? card.onClick : null}
          >
            <img src={card.image} alt={card.title} className="footer-img" />
            <div className="footer-title">{card.title}</div>
          </div>
        ))}
      </div>

      {/* My Trips Popup */}
      {showTripPopup && (
        <div className="trip-popup-overlay">
          <div className="trip-popup">
            <h2>My Trips</h2>
            <button className="close-btn" onClick={() => setShowTripPopup(false)}>×</button>
            <div className="trip-list">
              {sampleTrips.map((trip, idx) => (
                <div key={idx} className="trip-card">
                  <p><strong>Cities:</strong> {trip.cities.join(', ')}</p>
                  <p><strong>Transport:</strong> {trip.transport}</p>
                  <p><strong>Hotel:</strong> {trip.hotel}</p>
                  <p><strong>Total Fare:</strong> {trip.fare}</p>
                </div>
              ))}
            </div>
          </div>
        </div>
      )}

      {/* Travel Destinations Popup */}
      {showDestPopup && (
        <div className="trip-popup-overlay">
          <div className="trip-popup">
            <h2>My Travel Destinations</h2>
            <button className="close-btn" onClick={() => setShowDestPopup(false)}>×</button>

            <div className="add-dest">
              <input
                type="text"
                placeholder="Enter a destination"
                value={newDestination}
                onChange={(e) => setNewDestination(e.target.value)}
              />
              <button onClick={addDestination}>Add</button>
            </div>

            <ul className="dest-list">
              {destinations.map((dest, idx) => (
                <li key={idx}>
                  {dest}
                  <button onClick={() => removeDestination(idx)} className="remove-btn">Remove</button>
                </li>
              ))}
            </ul>
          </div>
        </div>
      )}
    </div>
  );
};

export default Dashboard;
