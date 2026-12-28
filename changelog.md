## 1.3.8

 - compatibility with Beautified Chat [Server]

## 1.3.7

 - "Auto-detect Name Aliases" now checks against all profile names of online players (meaning less false positives)

## 1.3.6

 - fix "Auto-detect Name Aliases" not being turn-off-able
 - [26.4] fix potential memory leak with blended head textures
 - [NeoForge] use `iconFile`/`bannerFile` (make mod icon visible in mod list)
 - [NeoForge] fix 3Dness preview not being padded

## 1.3.5

 - fix Fabric version range (allow to 26.4.1 and later)

## 1.3.4

 - port to 26.4

## 1.3.3

 - [1.21.9+] fix scrollbar position in "Before Line" mode

## 1.3.2

 - update Turkish (tr_tr) translations, thanks to iFair1!

## 1.3.1

 - don't log heads from Chat Heads (they'd appear as "[name head]" in the logs)

## 1.3.0

 - rework "Before Line": instead of manually rendering a Chat Head, add a player sprite component to the message just like "Before Name" does
 - compatibility: Chat Patches' history will now store the Chat Head in "Before Line" mode too
 - add "Chat Heads Right Padding" setting, which allows configuring the amount of padding pixels after a chat head

## 1.2.9

 - port to 26.3

## 1.2.8

 - update Ukranian (uk_ua) translations, thanks to Ch1sho!

## 1.2.7

 - update Turkish (tr_tr) translations, thanks to iFair1!

## 1.2.6

 - fix compatibility issue with TAB plugin's layout feature (ignore fake "slot" player info)

## 1.2.5

 - update Argentina Spanish (es_ar) translations, thanks to Texaliuz!

## 1.2.4

 - [1.21.9+] slightly improve compatibility with Chat Patches

## 1.2.3

 - [1.21.9+] make "Render Shadow" apply to "Before Name" rendering (allowing to turn off shadows, which will also move the heads down a pixel)

## 1.2.2

 - port to 26.1

While 26.1 means massive changes for the entire modding community, this port ended up being relatively straightforward.  
Thanks to shedaniel for pulling an allnighter to get Architectury Loom (and Cloth Config) ready!

Also, as always, report any issues you find!

## 1.2.2 (for 1.21.9/10)

 - [1.21.9/10] fix "Before Line" not rendering at all (I accidentally the whole code!)

## 1.2.1

 - [1.21.9+] implement "3Dness" for "Before Line" rendering
 - [1.21.9+] fix "3D" heads being taller than intended

## 1.2.0

Welcome to the 3rd dimension!

 - [1.21.9+] add "3Dness" config option, which can render the hat layer slightly bigger to make heads appear less flat

Example of "3Dness", or Fluffyness if you prefer:

![](https://raw.githubusercontent.com/dzwdz/chat_heads/refs/heads/main/assets/3Dness.png)

## 1.1.8

 - port to 1.21.11
 
note: "Before Line" rendering had to be rewritten, hopefully bug free

## 1.1.7

Quick followup fix for 1.1.6:

 - chat heads always use the "white" style (fixes e.g. chat heads in leave messages rendering with a yellowish tint)

## 1.1.6

Another really small but important bug fix!

 - fix an issue where translatable messages (e.g. join/whisper messages) could lose their style

## 1.1.5

 - fix translations JSON (oops!)

## 1.1.4

 - update Simplified Chinese (zh_cn), Traditional Chinese (zh_tw) and Japanese (ja_jp) translations, thanks to Internet Yamero!

## 1.1.3

 - fix click position being wrongfully offset in "Before Name" rendering

## 1.1.2

Breaking News: Single Source Code Character causes Havoc!

This tiny release fixes an important bug where name aliases and display names weren't always considered for player detection.  
Fixes e.g. nicknamed players on EssentialsX servers to not show a chat head despite a name alias being defined.

## 1.1.1

As expected, there were bugs!  
Chat Heads should now deal with all forms of text styling including § formatting codes correctly again.  
Keep the issue reports coming!

## 1.1.0

 - add "Auto-detect Name Aliases" feature, which detects responses to `/realname` commands on EssentialsX servers and automatically adds aliases for it (on by default)
 - [1.21.6+] fix "Missing Cloth Config" screen text being invisible

## 1.0.0

This is a large rewrite of the mod - it finally works how it always should have worked!  
(And it took an insane amount of work to make it work, work.)

If you care for a bit of technical babbling with some info strewn inbetween, do read on!

The reason for this rework is that in 1.21.9 Mojang added 2 types of "object" text components:  
Atlas sprites and player sprites, which allow putting any sprite or player head inside any text - chat, menus, signs, you name it!

Chat Heads now uses these player sprite text components.

On paper this should mean massively improved mod compatibility, since it's a vanilla feature.  
In fact, it appears Chat Heads is finally fully compatible with Caxton!  
The same may be true for Modern UI's text engine.

Servers will start making use of player sprites as well.  
There was already ways to do "server-side chat heads" by using special fonts allowing to print 1 pixel at a time.  
Now it's as easy as pie and due to that, Chat Heads will not add any heads itself, if it detects any in a received message.  
(Whether this is sane behavior, time will tell)

Player sprites do however come with some limitations.

In Vanilla, they are always 8x8 pixels without any padding, which can look quite bad in chat.  
To remedy this, Chat Heads adds 1 pixel of padding, making it consistent with regular characters. This only applies to chat, so it won't mess e.g. with signs.

They also suffer from transparency issues.  
This only really affects you if you changed Minecraft's "Chat Text Opacity" setting.  
What happens is that the hat layer of your skin blends together with the face, which can make the hat layer almost invisible.  
(On that note, Chat Heads still supports the old "Before Line" render mode, which does have a transparency fix.)

Speaking of hat layers, Chat Heads now respects Minecraft's "Skin Customization" settings.  
If you take your hat off, it won't show in chat either.

Finally, almost the entire player detection logic was rewritten.  
It's hard to say if this really changes anything, but it's much more gooder code now.

While I did a ton of testing, due to the large scale of changes, issues are to be expected.  
Please report any issue you find!

 \- Fourmisain