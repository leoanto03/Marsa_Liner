
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
	<security:authentication var="user" property="principal" />
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%-- <%@include file="/views/templates/panel-header-form.jsp"%> --%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" novalidate
				name="collectionforecastForm">
			<script>
			function sortTable(n) {
				  var table, rows, switching, i, x, y, shouldSwitch, dir, switchcount = 0;
				  table = document.getElementById("myTable");
				  switching = true;
				  //Set the sorting direction to ascending:
				  dir = "asc"; 
				  /*Make a loop that will continue until
				  no switching has been done:*/
				  while (switching) {
				    //start by saying: no switching is done:
				    switching = false;
				    rows = table.rows;
				    /*Loop through all table rows (except the
				    first, which contains table headers):*/
				    for (i = 1; i < (rows.length - 1); i++) {
				      //start by saying there should be no switching:
				      shouldSwitch = false;
				      /*Get the two elements you want to compare,
				      one from current row and one from the next:*/
				      x = rows[i].getElementsByTagName("TD")[n];
				      y = rows[i + 1].getElementsByTagName("TD")[n];
				      /*check if the two rows should switch place,
				      based on the direction, asc or desc:*/
				      if (dir == "asc") {
				        if (x.innerHTML.toLowerCase() > y.innerHTML.toLowerCase()) {
				          //if so, mark as a switch and break the loop:
				          shouldSwitch= true;
				          break;
				        }
				      } else if (dir == "desc") {
				        if (x.innerHTML.toLowerCase() < y.innerHTML.toLowerCase()) {
				          //if so, mark as a switch and break the loop:
				          shouldSwitch = true;
				          break;
				        }
				      }
				    }
				    if (shouldSwitch) {
				      /*If a switch has been marked, make the switch
				      and mark that a switch has been done:*/
				      rows[i].parentNode.insertBefore(rows[i + 1], rows[i]);
				      switching = true;
				      //Each time a switch is done, increase this count by 1:
				      switchcount ++;      
				    } else {
				      /*If no switching has been done AND the direction is "asc",
				      set the direction to "desc" and run the while loop again.*/
				      if (switchcount == 0 && dir == "asc") {
				        dir = "desc";
				        switching = true;
				      }
				    }
				  }
				}
			</script>
			
			<br>
				<div class="row">
				
				<div class="col-sm-10 col-md-3 ol-lg-3">
						<div class="form-group">
							<label for="inputPassword" class="control-label col-md-3 ">Sort By<span
										style="color: red;">*</span></label>
							<div class="col-md-7">
									
										
							<selectivity
														id="sortBy" list="sortByList"
														property="collectionforecast.sortBy"
														ng-model="collectionforecast.sortBy" name="sortBy"></selectivity>		
																
																
							</div>
						</div>
						

					</div>



 <div class="col-sm-10 col-md-3 ol-lg-3">
						<fieldset>
									<div class="form-group form-group-label-left">
										<label class="col-md-3 col-md-offset-1 control-label ">Company<span
										style="color: red;">*</span></label>
										<div class="col-md-7">
											 <div id="company_select" class="selectivity-input example-input selectivity-slot">
				<div class="selectivity-single-select">
				<input  type="text" class="selectivity-single-select-input">
				<div class="selectivity-single-result-container">
				<div class="selectivity-placeholder"></div>
				</div><i class="fa fa-sort-desc selectivity-caret"></i>
				</div>
				</div>
										</div>
									</div>
								</fieldset>
						

					</div>
					
  
           
					<div class="col-sm-10 col-md-3 ol-lg-3">
						<div class="form-group">
							<label for="inputPassword" class="control-label col-md-3 ">Customer<span
										style="color: red;">*</span></label>
							<div class="col-md-7">
									
										
										<select id="companyMultiSelect" multiple="multiple"
												name="multiselect[]" ng-model="collectionforecast.companyIdList"
												validation="required" friendly-name="Company"
												form-name="collectionforecastForm"
												ng-options="option.text as option.text for option in customerList"
												data-dropdownmultiselect>
												<option data-ng-repeat="option in customerList"
													value="{{getOptionId(option)}}"
													ng-selected="isOptionSelected(option)"
													data-ng-bind-template="{{option.text}}"></option>
											</select>						
																
																
																
							</div>
						</div>
						

					</div>
                     <div class="col-sm-10 col-md-3 ol-lg-3">
						<fieldset>
									<div class="form-group form-group-label-left">
										<label class="col-md-3 col-md-offset-1 control-label ">Date<span
										style="color: red;">*</span></label>
										<div class="col-md-7">
											<ng-bs3-datepicker data-ng-model="collectionforecast.date" id="date"
												name="date" form-name="collectionforecastForm" />
										</div>
									</div>
								</fieldset>
						

					</div>
					
					
					<div class="col-sm-12" align="center">
						
<button class="btn btn-primary"
								ng-click="view(collectionforecastForm,collectionforecast)">
								 View
							</button>
							<a id="GLExport" stype="display:none"
					href="filePath/collectionforecast.xlsx" download="collectionforecast.xlsx"></a>
							<security:authorize access="hasRole('${form_code}_${export}')">
							<button class="btn btn-primary"
								ng-click="exportExcel(collectionforecastForm,collectionforecast)">
								<i class="fa fa-download"> </i> Export Excel
							</button>

							
							
							</security:authorize>	
						

					</div>

				</div>
				<br>
				<br>
				<br>
				<div class="panel-body float-left padding-0" style="width: 61%;margin-left: 20%;">
				   <div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
				
				
				<thead class="dataTables-Main-Head">
				<tr>
				<th style=" text-align:  center;">FORMULA USED</th>
				
				</tr>
				<tr><th style="font-size:12px; text-align: center;">Expected payment in days :   (week 1 remittance *  week 1 actual payment + week 2 remittance *  week 2 actual payment + ............  week 8 remittance *  week 8 actual payment)  /Last 8 weeks remittance	
								
								</th>
								</tr><tr>
								<th style="font-size:12px;text-align: center;">	
	Expected date to receive :  Expected payment in days + Invoice Date</th>

				</tr>
				<tr>
				<th style="font-size: 12px;text-align: center;">Amount For Customer :If Forecast date > Expected date then  Total Invoice Amount else 0.</th>
				</tr>
				</thead>
				</table>
				</div>
				</div>
				
				<div class="panel-body float-left padding-0 "style="width:100%"  ng-if="view1" >
				  <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer" id="myTable" >
     <thead class="dataTables-Main-Head" >
    	 
							<tr>
								<th class="sorting" onclick="sortTable(0)">Date</th>
							    <th class="sorting" onclick="sortTable(1)" >Total(USD)</th>	
							    <th class="sorting"  onclick="sortTable(2)" ng-repeat="(trIndex, collection)  in nameList">{{collection}}</th>
							</tr>
						</thead >
						 <tbody class="dataTables-Main-Body" > 
      <tr data-ng-class="$index % 2 == 0 ? 'even' : 'odd'"  ng-repeat="(key, value) in collectionForeCastList[0] track by $index">
						<td >
						{{key}}
						</td>
					 <td>
						{{totalList[key]}}
						</td> 
						<td ng-repeat="r in collectionForeCastList">
						{{r[key]}}
						</td> 
						</tr>
						</tbody>
						</table>
						</div>
						</div>	
					
				</div>
			
				
				
			</form>
		</div>
	</div>
</div>