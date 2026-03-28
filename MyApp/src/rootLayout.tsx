import { createDrawerNavigator } from "@react-navigation/drawer";
import TabLayout from "./tabLayout";
import SettingScreen from "./pages/settingScreen";
import { Text } from "react-native-gesture-handler";
import Icon from 'react-native-vector-icons/Ionicons'; // <--- 1. Import it
import { IconButton } from "react-native-paper";
import { DrawerActions } from "@react-navigation/native";

const Drawer = createDrawerNavigator();

const RootLayout = () => {
  return (
    <Drawer.Navigator
      screenOptions={({ navigation }) => ({
        headerLeft: () => (
          <IconButton icon="menu" iconColor="#000" size={30} onPress={() => {
            navigation.openDrawer();
          }}></IconButton>
        ),
        swipeEnabled: true,
        swipeEdgeWidth: 100,
      })}
    >
      <Drawer.Screen name="Main" component={TabLayout} />
      <Drawer.Screen name="Settings" component={SettingScreen} />
    </Drawer.Navigator>
  );
};

export default RootLayout;