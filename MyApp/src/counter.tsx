import React, { useState } from 'react';
import { View, Text, Button } from 'react-native';

const Counter = () => {
    const [count, setCount] = useState(0);

    const increaseCounter = () => {
        setCount(count + 1);
    }

    const decreaseCounter = () => {
        setCount(count - 1);
    }

    return (
        <View >
            <Text>{count}</Text>
            <View style={{ flexDirection: 'row' }}>
                <Button title=  "increase" onPress={increaseCounter} />
                <Button title="decrease" onPress={decreaseCounter} />
            </View>
        </View>
    );  
}

export default Counter;