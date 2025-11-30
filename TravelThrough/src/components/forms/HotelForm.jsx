import React from 'react';

const HotelForm = ({ location, pricePerNight, starRating, Type, hotelName, onChange }) => (
  <>
    <input type="text" placeholder="Location" value={location} onChange={e => onChange('location', e.target.value)} />
    <input type="number" placeholder="Price Per Night" value={pricePerNight} onChange={e => onChange('pricePerNight', e.target.value)} />
    <input type="number" placeholder="Star Rating" value={starRating} min="1" max="5" onChange={e => onChange('starRating', e.target.value)} />
    <select value={Type} onChange={e => onChange('Type', e.target.value)}>
      <option value="">Room Type</option>
      <option value="Deluxe">Deluxe</option>
      <option value="Super Deluxe">Super Deluxe</option>
      <option value="Suite">Suite</option>
    </select>
  </>
);

export default HotelForm;
