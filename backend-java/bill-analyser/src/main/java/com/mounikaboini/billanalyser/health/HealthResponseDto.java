package com.mounikaboini.billanalyser.health;

import java.util.Map;

record HealthResponseDto(String gitUrl,String serviceName,HealthAPIEnum status,String version,Map<HealthAPIEnum,String> dependencies){}