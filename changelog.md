## 0.15.9

backport from 1.3.7:

 - "Auto-detect Name Aliases" now checks against all profile names of online players (meaning less false positives)

## 0.15.8

backport from 1.3.6:

 - fix "Auto-detect Name Aliases" not being turn-off-able
 - [NeoForge] use `iconFile`/`bannerFile` (make mod icon visible in mod list - in case they ever backport this)
 - [NeoForge] fix 3Dness preview not being rendered at all

## 0.15.7

 - [1.20.1, 1.21.1] compatibility with TalkArea (fix offset head position)

## 0.15.6

 - update Ukranian (uk_ua) translations, thanks to Ch1sho!

## 0.15.5

 - update Turkish (tr_tr) translations, thanks to iFair1!

## 0.15.4

 - fix compatibility issue with TAB plugin's layout feature (ignore fake "slot" player info)

## 0.15.3

 - update Argentina Spanish (es_ar) translations, thanks to Texaliuz!

## 0.15.2

- [1.19.2 - 1.21.6] fix automatic "Before Line" fallback for Caxton and ModernUI not working anymore (regression of 0.14.0)

## 0.15.1

- [1.21.5-] fix click positions yet again

## 0.15.0

 - backport "3Dness": a config option, which can render the hat layer slightly bigger to make heads appear less flat

Example of "3Dness", or Fluffyness if you prefer:

![](https://raw.githubusercontent.com/dzwdz/chat_heads/refs/heads/main/assets/3Dness.png)

## 0.14.2

 - fix translations JSON (oops!)

##  0.14.1

 - update Simplified Chinese (zh_cn), Traditional Chinese (zh_tw) and Japanese (ja_jp) translations, thanks to Internet Yamero!

## 0.14.0

 - add "Auto-detect Name Aliases" feature, which detects responses to `/realname` commands on EssentialsX servers and automatically adds aliases for it (on by default)
 - [1.21.6+] fix "Missing Cloth Config" screen text being invisible

## 0.13.22

- respect "Player Customization" - If you take your hat off, it won't show in chat either

## 0.13.21

- add option to render shadow below chat heads (on by default)
- render upside down players upside down