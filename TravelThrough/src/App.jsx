import React, { Component } from 'react';
import './App.css';
import { BASEURL, callApi,setSession } from './api';

class App extends Component {
  state = {
    activeTab: 'Flights',
  };

  setActiveTab = (tab) => {
    this.setState({ activeTab: tab });
  };

  renderForm = () => {
    const { activeTab } = this.state;

    switch (activeTab) {
      case 'Flights':
        return (
          <>
            <input type="text" placeholder="Departure city" />
            <input type="text" placeholder="Arrival city" />
            <input type="text" placeholder="Departure Date" />
          </>
        );
      case 'Trains':
        return (
          <>
            <input type="text" placeholder="From Station" />
            <input type="text" placeholder="To Station" />
            <input type="text" placeholder="Travel Date" />
          </>
        );
      case 'Buses':
        return (
          <>
            <input type="text" placeholder="From City" />
            <input type="text" placeholder="To City" />
            <input type="text" placeholder="Travel Date" />
          </>
        );
      case 'Hotels':
        return (
          <>
            <input type="text" placeholder="Check-in Date" />
            <input type="text" placeholder="Check-in Time" />
            <input type="text" placeholder="Number of Days" />
            <input type="text" placeholder="City or Location" />
          </>
        );
      case 'Cabs':
        return (
          <>
            <input type="text" placeholder="Pickup Location" />
            <input type="text" placeholder="Drop Location" />
            <input type="text" placeholder="Pickup Date" />
            <input type="text" placeholder="Pickup Time" />
          </>
        );
      default:
        return null;
    }
  };
  showPopup()
    {
        signinpage.style.display = "block";
        signuppage.style.display = "none";
        popup.style.display = "block";
    }
    closePopup(event)
    {
        if(event.target.id === "popup")
            popup.style.display = "none";
    }
    showSignUp()
    {
        signinpage.style.display = "none";
        signuppage.style.display = "block";
        popup.style.display = "block";
    }
    signUp()
    {
        fullname.style.border = "";
        emailid.style.border = "";
        role.style.border = "";
        password.style.border = "";
        confirmpassword.style.border = "";
        if(fullname.value === "")
        {
            fullname.style.border = "1px solid red";
            fullname.focus();
            return;
        }
        if(emailid.value === "")
        {
            emailid.style.border = "1px solid red";
            emailid.focus();
            return;
        }
        if(role.value === "")
        {
            role.style.border = "1px solid red";
            role.focus();
            return;
        }
        if(password.value === "")
        {
            password.style.border = "1px solid red";
            password.focus();
            return;
        }
        if(confirmpassword.value === "")
        {
            confirmpassword.style.border = "1px solid red";
            confirmpassword.focus();
            return;
        }
        if(password.value !== confirmpassword.value)
        {
            alert("Password and Confirm Password are not matched");
            password.style.border = "1px solid red";
            password.focus();
            return;
        }
        let data = JSON.stringify({
          fullname: fullname.value,
          emailid: emailid.value,
          role: role.value,
          password: password.value
      });
      callApi("POST", BASEURL + "users/signup", data, this.signupResponse);
    }
    signupResponse(response)
    {
        let data = response.split("::");
        alert(data[1]);
    }
    forgotPassword()
    {
        signinusername.style.border = "";
        if(signinusername.value === "")
        {
            signinusername.style.border = "1px solid red";
            signinusername.focus();
            return;
        }
        let data = JSON.stringify({
            emailid : signinusername.value
        });
        callApi("POST", BASEURL + "users/forgotpassword", data, this.forgotPasswordResponse)
    }
    forgotPasswordResponse(response)
    {
        let data = response.split("::");
        //alert(data[1]);
        if(data[0] === "200")
            resp.style.color = "green";
        else
            resp.style.color = "red";

        resp.innerHTML = "<br/>" + data[1];
    }
    signIn()
    {
        signinusername.style.border = "";
        signinpassword.style.border = "";
        if(signinusername.value === "")
        {
            signinusername.style.border = "1px solid red";
            signinusername.focus();
            return;
        }
        if(signinpassword.value === "")
        {
            signinpassword.style.border = "1px solid red";
            signinpassword.focus();
            return;
        }
        let data = JSON.stringify({
          emailid: signinusername.value,
          password: signinpassword.value
      });
      callApi("POST", BASEURL + "users/signin", data, this.signInResponse);
    }
    signInResponse(response)
    {
      let data = response.split("::");
        if(data[0] === "200")
        {
            setSession("CSRID", data[1], 1);
            window.location.replace("/Dashboard");
        }
        else
        {
            resp.style.color = "red";
            resp.innerHTML = "<br/>" + data[1];
        }
    }
    
  render() {
    const { activeTab } = this.state;
    
    return (
        
      <div className="app">
        <div id='popup' onClick={(event)=>this.closePopup(event)}>
                    <div id='popupWindow'>
                        <div id='signinpage'>
                            <div className='signinTitle'>Sign In
                            </div>
                            <div className='signindiv'>
                                <label className='usernamelabel'>Username*</label>
                                <input id='signinusername' type='text' />
                                <label className='passwordlabel'>Password*</label>
                                <input id='signinpassword' type='password' />
                                <div className='forgotpassword'>
                                    <label>Forgot </label>
                                    <label className='forgotpasswordlabel' onClick={()=>this.forgotPassword()}>Password?</label>
                                </div>
                                <button onClick={()=>this.signIn()}>Sign In</button>
                                <div className='spacediv' id='resp'></div>
                                <div className='createaccount'>
                                    <label>Don't have an account?</label>
                                    <label className='signupnowlabel' onClick={()=>this.showSignUp()}>SIGN UP NOW</label>
                                </div>
                            </div>
                        </div>
                        <div id='signuppage'>
                            <div className='signupTitle'>Create new account</div>
                            <div className='signupdiv'>
                                <label>Full Name*</label>
                                <input id='fullname' type='text' />
                                <label>Email ID*</label>
                                <input id='emailid' type='text' />
                                <label>Select Role*</label>
                                <select id='role'>
                                    <option value=''></option>
                                    <option value='1'>Admin</option>
                                    <option value='2'>User</option>
                                </select>
                                <label>Password*</label>
                                <input id='password' type='password' />
                                <label>Confirm Password*</label>
                                <input id='confirmpassword' type='password' />
                                <button onClick={()=>this.signUp()}>Register</button>
                                <div className='signinnavigation'>
                                    <span>Already have an account? </span>
                                    <span className='signinspan' onClick={()=>this.showPopup()}>SIGN IN</span>
                                </div>
                            </div>
                        </div>
                    </div>
    </div>

        {/* Navbar */}
        <nav className="navbar">
          <div className="logo">TravelThrough</div>
          <div className="nav-links">
            <a href="#">Trains</a>
            <a href="#">Flights</a>
            <a href="#">Buses</a>
            <a href="#">Hotels</a>
            <a href="#">Cabs</a>
            <a href="#">Deals</a>
          </div>
          <div className="nav-actions">
            <div className='a'>My Trips</div>
            <button className="sign-in-btn" onClick={()=>this.showPopup()}>Sign In</button>
          </div>
        </nav>

        {/* Hero Section */}
        <section className="hero">
          <h1>Book Your Perfect Trip</h1>
          <div className="booking-box">
            <div className="tabs">
              {['Flights', 'Trains', 'Buses', 'Hotels', 'Cabs'].map((tab) => (
                <button
                  key={tab}
                  className={`tab ${activeTab === tab ? 'active' : ''}`}
                  onClick={() => this.setActiveTab(tab)}
                >
                  {tab}
                </button>
              ))}
            </div>
            <div className="form">{this.renderForm()}</div>
            <button className="search-btn" onClick={()=>this.showPopup()}>Search {activeTab}</button>
          </div>
        </section>

        {/* Popular Destinations */}
        <section className="destinations">
          <h2>Popular Destinations</h2>
          <div className="destinations-grid">
            <div className="destination-card">
              <img src="paris.jpg" alt="Paris" />
              <div className="caption">Paris, France</div>
            </div>
            <div className="destination-card">
              <img src="dubai.jpg" alt="Dubai" />
              <div className="caption">Dubai, UAE</div>
            </div>
            <div className="destination-card">
              <img src="tokyo.jpg" alt="Tokyo" />
              <div className="caption">Tokyo, Japan</div>
            </div>
            <div className="destination-card">
              <img src="newyork.jpg" alt="New York" />
              <div className="caption">New York, USA</div>
            </div>
          </div>
        </section>

        {/* Why Choose Us */}
        <section className="why-choose">
          <h2>Why choose TravelThrough</h2>
          <div className="features">
            <div className="feature">
              <div className="icon">⚡</div>
              <h3>Real-Time Updates</h3>
              <p>Get instant notifications about your booking status and travel alerts.</p>
            </div>
            <div className="feature">
              <div className="icon">💰</div>
              <h3>Best Prices</h3>
              <p>Compare prices across multiple providers to get best deals.</p>
            </div>
            <div className="feature">
              <div className="icon">📋</div>
              <h3>Easy Management</h3>
              <p>Manage all your bookings in one place with our itinerary planner.</p>
            </div>
          </div>
        </section>
      </div>
    );
  }
}

export default App;
