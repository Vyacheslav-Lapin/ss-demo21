package ibs.training.spring.security.ssdemo2.common;

import lombok.experimental.UtilityClass;
import org.hibernate.proxy.HibernateProxy;

@UtilityClass
public class HibernateUtils {

  @SuppressWarnings("unchecked")
  public static <T> Class<T> getEffectiveClass(T o) {
    return (Class<T>) (o instanceof HibernateProxy proxy
                       ? proxy.getHibernateLazyInitializer()
                              .getPersistentClass()
                       : o.getClass());
  }
}
