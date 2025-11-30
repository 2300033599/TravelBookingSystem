import React from 'react';

const FlightForm = ({ source, destination, departureTime, airline, flightNumber, onChange }) => (
  <>
    <input type="text" placeholder="From City" value={source} onChange={e => onChange('source', e.target.value)} />
    <input type="text" placeholder="To City" value={destination} onChange={e => onChange('destination', e.target.value)} />
    <input type="time" value={departureTime} onChange={e => onChange('departureTime', e.target.value)} />
    <input type="text" placeholder="Airline" value={airline} onChange={e => onChange('airline', e.target.value)} />
    <input type="text" placeholder="Flight Number" value={flightNumber} onChange={e => onChange('flightNumber', e.target.value)} />
  </>
);

export default FlightForm;
