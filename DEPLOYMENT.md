# Production Deployment Guide

## ✅ Pre-Flight Checklist

Before deploying UselessPlugin to a production server:

### 1. **Server Requirements**
- [ ] Paper/Spigot 1.21.1 or higher
- [ ] Java 21 or higher
- [ ] At least 512MB RAM allocated to the server
- [ ] World backup created

### 2. **Build the Plugin**

#### Option A: Maven (Recommended)
```bash
mvn clean package
```
The JAR will be in `target/useless-plugin-1.0-SNAPSHOT.jar`

#### Option B: GitHub Actions (CI/CD)
Push to GitHub and the JAR will be built automatically (if configured).

#### Option C: Pre-built Release
Download from the Releases page.

### 3. **Configuration Review**

Edit `config.yml` after first run:

```yaml
# Adjust chaos interval (in seconds)
chaos-interval: 300  # 5 minutes (increase for less chaos)

# Disable specific features if needed
events:
  falling-floor: false  # Might break builds
  
mobs:
  long-zombies: false  # Can cause lag with many zombies

performance:
  task-interval: 20  # Keep at 20 (1 second) for best performance
```

### 4. **Permission Setup**

Add to your permissions plugin (LuckPerms, PermissionsEx, etc.):

```yaml
groups:
  admin:
    permissions:
      - useless.admin  # All commands
  moderator:
    permissions:
      - useless.chaos  # /chaos command only
```

### 5. **Testing Protocol**

Before announcing to players:

1. **Test in staging environment** (if available)
2. **Test all commands** with a test account
3. **Monitor TPS** with `/tps` or Spark
4. **Check logs** for any errors
5. **Test with 2-3 players** before full release

### 6. **Performance Tuning**

#### Reduce Lag:
- Increase `task-interval` to 40 (2 seconds) or 60 (3 seconds)
- Disable `falling-floor` and `mob-swap` events
- Set `chaos-interval` to 600 (10 minutes) or higher

#### Monitor Performance:
```bash
# Install Spark profiler
https://spark.lucko.me/

# Check TPS
/tps

# Check timings
/timings paste
```

### 7. **Known Compatibility Issues**

- **WorldGuard/GriefPrevention**: Some events may bypass protections
- **EssentialsX**: `/fakeop` might conflict with actual OP
- **CoreProtect**: Events are logged, but might look suspicious
- **Anti-cheat plugins**: `/baby`, `/giant` might trigger fly checks

**Solutions:**
- Whitelist UselessPlugin in anti-cheat config
- Disable specific events in protected areas (manual code edit required)

### 8. **Backup Strategy**

Before deployment:
```bash
# Backup world
cp -r world world_backup_$(date +%Y%m%d)

# Backup plugins
cp -r plugins plugins_backup_$(date +%Y%m%d)
```

### 9. **Rollback Plan**

If things go wrong:

1. Stop server
2. Remove `UselessPlugin.jar` from `plugins/`
3. Delete `plugins/UselessPlugin/` folder
4. Restore world backup if needed
5. Start server

### 10. **Announcing to Players**

Recommended announcement:

```
🎉 NEW: UselessPlugin is now active!

Try these commands:
- /uselessitems - Get all the chaos items
- /clutch - Can you survive?
- /baby or /giant - Change your size

Random chaos events will happen every 5 minutes!
Type /help useless for more info.

⚠️ This is for fun - don't rage quit! 😄
```

## 🚀 Deployment Steps

### Production Server Deployment:

```bash
# 1. Stop server
screen -r minecraft
/stop

# 2. Upload plugin
scp target/useless-plugin-1.0-SNAPSHOT.jar user@server:/path/to/server/plugins/

# 3. Set permissions
chmod 644 /path/to/server/plugins/useless-plugin-1.0-SNAPSHOT.jar

# 4. Start server
cd /path/to/server
java -Xmx4G -Xms2G -jar paper.jar --nogui

# 5. Monitor startup
tail -f logs/latest.log | grep -i useless
```

### Expected Log Output:
```
[12:00:00 INFO]: [UselessPlugin] Enabling UselessPlugin v1.0-SNAPSHOT
[12:00:00 INFO]: [UselessPlugin] UselessPlugin has been enabled! Prepare for chaos.
[12:00:00 INFO]: [UselessPlugin] Chaos events scheduled every 300 seconds.
[12:00:00 INFO]: [UselessPlugin] All features loaded successfully!
```

### Error Troubleshooting:

#### "Command 'X' not found in plugin.yml"
- The plugin.yml is missing entries
- Rebuild the plugin or check the file

#### "UnsupportedClassVersionError"
- Server is running Java < 21
- Update Java or rebuild for Java 17

#### "NoClassDefFoundError: net/kyori/adventure"
- Wrong Paper API version
- Update server to Paper 1.21.1+

## 📊 Monitoring

### Health Checks:
```bash
# Check if loaded
/plugins | grep Useless

# Check errors
tail -f logs/latest.log | grep -i "error\|exception"

# Check TPS
/tps
```

### Metrics to Watch:
- **TPS**: Should stay above 19.5
- **RAM usage**: Monitor for memory leaks
- **Player complaints**: Balance fun vs. annoyance

## 🛡️ Security Considerations

- `/fakeop` and `/fakeban` are **trolling only** - they don't grant real permissions
- Chaos events **can't destroy blocks permanently** (falling blocks are entities)
- No file system or network access
- All features are server-side (no client security risk)

## 🔄 Updates

To update the plugin:
```bash
1. /stop
2. Replace JAR file
3. Restart
4. Config is preserved (check for new options)
```

## 📞 Support

If issues arise:
1. Check `logs/latest.log`
2. Review configuration
3. Test in single-player/test server
4. Open GitHub issue with logs

---

**Ready to deploy?** Follow the checklist above and enjoy the chaos! 🎉
