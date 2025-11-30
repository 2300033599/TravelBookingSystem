import React from 'react';

const CabForm = ({ location, cabType, cabNumber, provider, onChange }) => (
  <>
    <input type="text" placeholder="Location" value={location} onChange={e => onChange('location', e.target.value)} />
    <input type="text" placeholder="Cab Type" value={cabType} onChange={e => onChange('cabType', e.target.value)} />
    
    <input type="text" placeholder="Provider" value={provider} onChange={e => onChange('provider', e.target.value)} />
  </>
);

export default CabForm;
