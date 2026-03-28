import { createBottomTabNavigator } from "@react-navigation/bottom-tabs";
import HomeScreen from "./pages/homeScreen";
import ProfileScreen from "./pages/profileScreen";
import Icons from 'react-native-vector-icons/Ionicons';
import defaultTabBarOptions from "./bottomTab";
import { Gesture, GestureDetector } from "react-native-gesture-handler";

const Tab = createBottomTabNavigator();

const TabLayout = () => {

  const swipeGesture = Gesture.Pan()
    .onUpdate((event) => {
      console.log("event");
    })

  return (
    <Tab.Navigator screenOptions={({ route }) => ({
      ...defaultTabBarOptions,
      tabBarIcon: (({ focused, color, size }) => {
        return <Icons name={route.name.toLowerCase()} size={size} color={color} disabled={!focused} />
      }),
      headerShown: false
    })}>
      <Tab.Screen name="home" component={HomeScreen} />
      <Tab.Screen name="person" component={ProfileScreen} />
    </Tab.Navigator>
  );
};

export default TabLayout;