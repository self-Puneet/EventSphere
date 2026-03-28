import React from 'react';
import { Text } from 'react-native';

type GreetingProps = {
    name: string;
}

const Greeting = (props: GreetingProps) => {
    return (
        <Text>Hello {props.name}</Text>
    );
}

export default Greeting;