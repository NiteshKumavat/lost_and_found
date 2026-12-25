function UserGreeting(props) {
    return (
        props.isLoggedIn ? (
            <h2>hii</h2>
        ) : (
            <h2>Hii</h2>
        )
    )
}

export default UserGreeting
