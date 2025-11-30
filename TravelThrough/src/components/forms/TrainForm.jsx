import React from 'react';

const TrainForm = ({ source, destination, departureTime, trainName, trainNumber, classType, totalSeats, onChange }) => (
  <>
    <input type="text" placeholder="From City" value={source} onChange={e => onChange('source', e.target.value)} />
    <input type="text" placeholder="To City" value={destination} onChange={e => onChange('destination', e.target.value)} />
    <input type="date" value={departureTime} onChange={e => onChange('departureTime', e.target.value)} />
    <select value={classType} onChange={e => onChange('classType', e.target.value)}>
      <option value="">Class Type</option>
      <option value="Sleeper">Sleeper</option>
      <option value="AC 3-Tier">AC 3-Tier</option>
      <option value="AC 2-Tier">AC 2-Tier</option>
      <option value="First">First</option>
    </select>
    
  </>
);

export default TrainForm;
