import { useState } from "react";

function Counter() {
  const [count, setCount] = useState(0);

  return (
    <div className="container">
      <div className="card">
        <h1>Counter App</h1>
        <h2>{count}</h2>

        <div className="buttons">
          <button onClick={() => setCount(count - 1)}>Decrement</button>
          <button onClick={() => setCount(count + 1)}>Increment</button>
        </div>
      </div>
    </div>
  );
}

export default Counter;