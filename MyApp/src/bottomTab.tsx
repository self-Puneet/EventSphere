import { BottomTabNavigationOptions } from "@react-navigation/bottom-tabs";

const defaultTabBarOptions: BottomTabNavigationOptions = {
  headerShown: false,

  tabBarShowLabel: true,
  tabBarActiveTintColor: '#6C5CE7',
  tabBarInactiveTintColor: '#999',

  tabBarStyle: {
    backgroundColor: '#fff',
    borderTopWidth: 0,
    elevation: 10, // Android shadow
    height: 60,
    paddingBottom: 6,
  },

  tabBarLabelStyle: {
    fontSize: 12,
    marginBottom: 4,
  },

  tabBarIconStyle: {
    marginTop: 4,
  },
};

export default defaultTabBarOptions;