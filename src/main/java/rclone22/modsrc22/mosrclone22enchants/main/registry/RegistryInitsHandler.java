package rclone22.modsrc22.mosrclone22enchants.main.registry;


import rclone22.modsrc22.mosrclone22enchants.main.registryutils.ClassRegister;

///  All events in this class must not be static else must be called to the otherClassedEvent() method
///
public class RegistryInitsHandler
{


    public static void otherClassedEvent()
    {

        ClassRegister.registEventClassByString(
                new String[]{"minecraft"},
                "rclone22.modsrc22.rclone22modlib.main.registry.RegistryInitsHandler",
                "rclone22.modsrc22.mosrclone22enchants.main.events.InGameEvents"

        );


    }

   public void doNothingIg()
   {

   }


}
