package kz.iitu.springlab01.config;

import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("lab13")
@EnableCaching
public class Lab13CacheConfig {}
