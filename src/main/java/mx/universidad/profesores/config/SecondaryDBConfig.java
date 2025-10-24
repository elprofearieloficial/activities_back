package mx.universidad.profesores.config;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.JpaVendorAdapter;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.core.env.Environment;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableTransactionManagement
@EnableAutoConfiguration
@ComponentScan
@EnableJpaRepositories(
  entityManagerFactoryRef = "secondEntityManagerFactoryBean",
  transactionManagerRef = "secondTransactionManager",
  basePackages = { "mx.universidad.profesores.repository"}
)
public class SecondaryDBConfig {

	@Autowired
	private Environment environment;

	@Bean(name = "secondDataSource")
	public DataSource dataSource(){
		DriverManagerDataSource dataSource = new DriverManagerDataSource();
		dataSource.setUrl(environment.getProperty("profesores.datasource.url"));
		dataSource.setDriverClassName(environment.getProperty("profesores.datasource.driver-class-name"));
		dataSource.setUsername(environment.getProperty("profesores.datasource.username"));
		dataSource.setPassword(environment.getProperty("profesores.datasource.password"));

		return dataSource;
	}

	@Bean(name = "secondEntityManagerFactoryBean")
	public LocalContainerEntityManagerFactoryBean entityManagerFactoryBean(){
		LocalContainerEntityManagerFactoryBean bean = new LocalContainerEntityManagerFactoryBean();
		bean.setDataSource(dataSource());
		bean.setPackagesToScan("mx.universidad.profesores.entity");

		JpaVendorAdapter adapter = new HibernateJpaVendorAdapter();
		bean.setJpaVendorAdapter(adapter);

		Map<String,String> props = new HashMap<>();
		props.put("hibernate.dialect","org.hibernate.dialect.MySQLDialect");
		props.put("hibernate.show_sql","true");
		props.put("hibernate.hbm2ddl.auto","update");
		bean.setJpaPropertyMap(props);

		return bean;
	}

	@Bean(name = "secondTransactionManager")
	public PlatformTransactionManager transactionManager(){
		JpaTransactionManager manager = new JpaTransactionManager();
		manager.setEntityManagerFactory(entityManagerFactoryBean().getObject());
		return manager;
	}
}
