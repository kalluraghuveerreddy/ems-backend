package com.raghu.emsbackend.config;

import com.raghu.emsbackend.filters.CustomFilter;
import com.raghu.emsbackend.interceptors.CustomInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.lang.Nullable;
import org.springframework.scheduling.annotation.AsyncConfigurer;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

@Configuration
public class AppConfig implements AsyncConfigurer, WebMvcConfigurer {

    private ThreadPoolExecutor executor;
    @Autowired
    private CustomInterceptor customInterceptor;
    @Autowired
    private CustomFilter customFilter;

    //@Bean
    public Executor myThreadPoolTaskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(2);
        executor.setMaxPoolSize(4);
        executor.setQueueCapacity(3);
        executor.setThreadNamePrefix("MyThreadPool-");
        executor.initialize();
        return executor;
    }

    //@Bean
    public Executor myThreadPoolExecutor() {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(2, 4, 3,
                TimeUnit.MINUTES, new ArrayBlockingQueue<>(3), new CustomThreadFactory());
        return executor;
    }

    public class CustomThreadFactory implements ThreadFactory {

        public final AtomicInteger threadCount = new AtomicInteger(1);

        @Override
        public Thread newThread(Runnable r) {
            Thread thread = new Thread(r);
            thread.setName("CustomThread-" + threadCount.getAndIncrement());
            return thread;
        }
    }

    @Nullable
    @Override
    public synchronized Executor getAsyncExecutor() {
        if (executor == null) {
            executor = new ThreadPoolExecutor(2, 4, 3,
                    TimeUnit.MINUTES, new ArrayBlockingQueue<>(3), new CustomThreadFactory());
        }
        return executor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(customInterceptor)
                .addPathPatterns("/api/v1/employees/readAll")
                .excludePathPatterns("/api/v1/employees/read/*");
    }

    @Bean
    public FilterRegistrationBean<CustomFilter> filterRegistrationBean() {
        FilterRegistrationBean<CustomFilter> filterRegistrationBean = new FilterRegistrationBean<>();
        filterRegistrationBean.setFilter(customFilter);
        filterRegistrationBean.addUrlPatterns("/api/v1/employees/readAll");
        filterRegistrationBean.setOrder(1);
        return filterRegistrationBean;
    }
}
