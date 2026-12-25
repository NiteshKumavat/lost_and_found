import picture from "./profile.png";

function Card(){
    return (
        <div className="card">
            <img className="card-image" alt="This is my image" src={picture} height={200}/>
            <h2 className="card-title">Nitesh Kumavat</h2>
            <p className="card-text">This is my react learning course and i am enjoying it.</p>
        </div>
    )
}

export default Card