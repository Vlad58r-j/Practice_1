package com.example.practice.config;

import io.micrometer.core.aop.TimedAspect;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@EnableAspectJAutoProxy
public class MicrometrConfig {
    @Bean
    public TimedAspect timeAspect(MeterRegistry registry) {
        return new TimedAspect(registry);
    }
}
