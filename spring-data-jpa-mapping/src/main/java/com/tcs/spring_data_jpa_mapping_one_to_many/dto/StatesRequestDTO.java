package com.tcs.spring_data_jpa_mapping_one_to_many.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StatesRequestDTO {

	private Integer countryId;
	private Integer statesId;
	private String statesName;
}
