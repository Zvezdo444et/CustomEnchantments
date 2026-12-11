package zvezdo4et.customenchantments.Listeners;

import org.bukkit.*;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import zvezdo4et.customenchantments.Enchantments.*;

import java.util.Random;

public class EntityByEntityDamageListener implements Listener {
    private final Random random = new Random();

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onEntityDmg(EntityDamageByEntityEvent e) {
        if (!(e.getDamager() instanceof LivingEntity attacker)) return;
        if (attacker.getEquipment() == null) return;

        ItemStack item = attacker.getEquipment().getItemInMainHand();
        if (item.getType() == Material.AIR || !item.hasItemMeta()) return;
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return;

        // Каждое зачарование проверяется независимо: несоответствие типа предмета
        // пропускает только это зачарование, а не все остальные на предмете.
        String materialName = item.getType().toString();
        boolean isSword = materialName.endsWith("_SWORD");
        boolean isAxe = materialName.endsWith("_AXE");
        Entity damaged = e.getEntity();

        if (isSword && meta.hasEnchant(FreezingEnchantment.INSTANCE)) {
            int level = meta.getEnchantLevel(FreezingEnchantment.INSTANCE);
            if (damaged instanceof LivingEntity livingDamaged) {
                int chance = random.nextInt(100) + 1;
                switch (level) {
                    case 1:
                        if (chance <= 20) {
                            spawnFreezingEffects(livingDamaged.getLocation());
                            livingDamaged.addPotionEffect(new PotionEffect(
                                    PotionEffectType.SLOW,
                                    20 * 3,
                                    2,
                                    true,
                                    false
                            ));
                        }
                        break;
                    case 2:
                        if (chance <= 27) {
                            spawnFreezingEffects(livingDamaged.getLocation());
                            livingDamaged.addPotionEffect(new PotionEffect(
                                    PotionEffectType.BLINDNESS,
                                    30,
                                    2,
                                    true,
                                    false
                            ));
                            livingDamaged.addPotionEffect(new PotionEffect(
                                    PotionEffectType.SLOW,
                                    20 * 4,
                                    2,
                                    true,
                                    false
                            ));
                        }
                        break;
                }
            }
        }

        if (isAxe && meta.hasEnchant(LightningEnchantment.INSTANCE)) {
            int level = meta.getEnchantLevel(LightningEnchantment.INSTANCE);
            LightningEnchantment.INSTANCE.onHit(e, level);
        }

        if ((isSword || isAxe) && meta.hasEnchant(PoisoningEnchantment.INSTANCE)) {
            int level = meta.getEnchantLevel(PoisoningEnchantment.INSTANCE);
            if (damaged instanceof LivingEntity livingDamaged) {
                int chance = random.nextInt(100) + 1;
                switch (level) {
                    case 1:
                        if (chance <= 25) {
                            livingDamaged.addPotionEffect(new PotionEffect(
                                    PotionEffectType.POISON,
                                    20 * 3,
                                    0,
                                    true,
                                    false
                            ));
                        }
                        break;
                    case 2:
                        if (chance <= 35) {
                            livingDamaged.addPotionEffect(new PotionEffect(
                                    PotionEffectType.POISON,
                                    20 * 5,
                                    1,
                                    true,
                                    false
                            ));
                        }
                        break;
                }
            }
        }

        if (isSword && meta.hasEnchant(WitheringEnchantment.INSTANCE)) {
            int level = meta.getEnchantLevel(WitheringEnchantment.INSTANCE);
            if (damaged instanceof LivingEntity livingDamaged) {
                int chance = random.nextInt(100) + 1;
                switch (level) {
                    case 1:
                        if (chance <= 20) {
                            livingDamaged.addPotionEffect(new PotionEffect(
                                    PotionEffectType.WITHER,
                                    20 * 3,
                                    2,
                                    true,
                                    false
                            ));
                        }
                        break;
                    case 2:
                        if (chance <= 25) {
                            livingDamaged.addPotionEffect(new PotionEffect(
                                    PotionEffectType.WITHER,
                                    20 * 3,
                                    3,
                                    true,
                                    false
                            ));
                        }
                        break;
                    case 3:
                        if (chance <= 30) {
                            livingDamaged.addPotionEffect(new PotionEffect(
                                    PotionEffectType.WITHER,
                                    20 * 3,
                                    4,
                                    true,
                                    false
                            ));
                        }
                        break;
                    case 4:
                        if (chance <= 38) {
                            livingDamaged.addPotionEffect(new PotionEffect(
                                    PotionEffectType.WITHER,
                                    20 * 3,
                                    5,
                                    true,
                                    false
                            ));
                        }
                        break;
                }
            }
        }

        if ((isSword || isAxe) && meta.hasEnchant(LightTrailEnchantment.INSTANCE)) {
            if (damaged instanceof LivingEntity livingDamaged) {
                int chance = random.nextInt(100) + 1;
                if (chance <= 5) {
                    livingDamaged.addPotionEffect(new PotionEffect(
                            PotionEffectType.GLOWING,
                            20 * 15,
                            1,
                            true,
                            false
                    ));
                }
            }
        }

        if (isAxe && meta.hasEnchant(HastyEnchantment.INSTANCE) && attacker instanceof Player player) {
            int level = meta.getEnchantLevel(HastyEnchantment.INSTANCE);
            int chance = random.nextInt(100) + 1;
            switch (level) {
                case 1:
                    if (chance <= 20) {
                        player.addPotionEffect(new PotionEffect(
                                PotionEffectType.FAST_DIGGING,
                                20 * 15,
                                0,
                                true,
                                true
                        ));
                    }
                    break;
                case 2:
                    if (chance <= 25) {
                        player.addPotionEffect(new PotionEffect(
                                PotionEffectType.FAST_DIGGING,
                                20 * 15,
                                1,
                                true,
                                true
                        ));
                    }
                    break;
            }
        }

        if ((isSword || isAxe) && meta.hasEnchant(BloodlustEnchantment.INSTANCE) && attacker instanceof Player damager) {
            int level = meta.getEnchantLevel(BloodlustEnchantment.INSTANCE);
            if (damaged instanceof LivingEntity livingDamaged) {
                int chance = random.nextInt(100) + 1;
                switch (level) {
                    case 1:
                        if (chance <= 6) {
                            applyBloodlust(livingDamaged, damager, 1); // 1 сердце
                        }
                        break;
                    case 2:
                        if (chance <= 9) {
                            applyBloodlust(livingDamaged, damager, 1.5); // 1.5 сердца
                        }
                        break;
                    case 3:
                        if (chance <= 10) {
                            applyBloodlust(livingDamaged, damager, 2); // 2 сердца
                        }
                        break;
                    case 4:
                        if (chance <= 10) {
                            applyBloodlust(livingDamaged, damager, 2.5); // 2.5 сердца
                        }
                        break;
                }
            }
        }
    }

    private void spawnFreezingEffects(Location location) {
        World world = location.getWorld();
        if (world == null) return;
        Location center = location.clone().add(0.5, 1.0, 0.5);

        world.spawnParticle(Particle.SNOW_SHOVEL, center, 30, 0.8, 0.5, 0.8, 0.05);
        world.spawnParticle(Particle.CLOUD, center, 15, 0.4, 0.2, 0.4, 0.01);
        world.spawnParticle(Particle.ASH, center, 10, 0.3, 0.1, 0.3, 0);

        world.playSound(center, Sound.BLOCK_GLASS_BREAK, 0.3f, 1.5f);
        world.playSound(center, Sound.BLOCK_SNOW_BREAK, 0.4f, 0.8f);
    }

    private void applyBloodlust(LivingEntity damaged, Player damager, double hearts) {
        double damage = hearts * 2;
        double newDamagedHealth = Math.max(0, damaged.getHealth() - damage);
        damaged.setHealth(newDamagedHealth);

        double newAttackerHealth = Math.min(damager.getMaxHealth(), damager.getHealth() + damage);
        damager.setHealth(newAttackerHealth);
    }
}
