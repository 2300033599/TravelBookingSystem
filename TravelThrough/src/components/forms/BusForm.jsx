import React from 'react';

const BusForm = ({ source, destination, departureTime, busType, totalSeats, onChange }) => (
  <>
    <input type="text" placeholder="From City" value={source} onChange={e => onChange('source', e.target.value)} />
    <input type="text" placeholder="To City" value={destination} onChange={e => onChange('destination', e.target.value)} />
    <input type="datetime-local" value={departureTime} onChange={e => onChange('departureTime', e.target.value)} />
    <select value={busType} onChange={e => onChange('busType', e.target.value)}>
      <option value="">Select Bus Type</option>
      <option value="AC">AC</option>
      <option value="Non-AC">Non-AC</option>
    </select>
  </>
);

export default BusForm;
