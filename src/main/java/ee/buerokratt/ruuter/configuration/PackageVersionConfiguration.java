package ee.buerokratt.ruuter.configuration;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

@Getter
@Configuration
@PropertySources({
    @PropertySource(value = "file:/app/.env", ignoreResourceNotFound = true),
    @PropertySource(value = "file:${user.dir}/app/.env", ignoreResourceNotFound = true)
})
public class PackageVersionConfiguration {

    @Value("${BUILDTIME:unknown}")
    private Long buildTime;

    @Value("${MAJOR:0}")
    private String major;

    @Value("${MINOR:0}")
    private String minor;

    @Value("${PATCH:0}")
    private String patch;
}
