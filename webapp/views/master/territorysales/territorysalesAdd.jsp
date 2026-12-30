
<style>
input.check-box-style {
	margin-left: 90px;
	width: 40px;
	height: 22px;
}
.table>thead>tr>th {
	padding: 8px 30px 8px 15px;
	background: #1c0669 !important;
	color: #fff;
	font-size: 15px;
	
}

td, th{
border: 1px solid #dddddd;
}

tbody:nth-child(1){
position:sticky;
}

.HeaderFreeze .first-col {
 position:sticky;
  left:0;
  z-index:1;
  }
  
 
</style>



<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="localForm" class="form-horizontal" novalidate>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label">From Region<span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="regionlist" property="salesplan.region" ng-if = "!isEdit"
										id="region" ng-model="salesplan.region" validation="required"
										name="region" form-name="localForm" friendly-name="Region" disabled="TCFlag || LCFlag || CCFlag || ACFlag"></selectivity>
								</div>
								
								<div class="col-md-5">
									<selectivity list="regionlist" property="salesplan.region" ng-if = "isEdit"
										id="region" ng-model="salesplan.region" validation="required"
										name="region" form-name="localForm" friendly-name="Region" disabled="true"></selectivity>
								</div>
								
								
							</div>
							
							
								<div class="form-group" ng-if="!CCFlag">
					<label class="col-md-4 control-label">From Country<span
						style="color: red;">*</span></label>
					<div class="col-md-5">
						<selectivity list="countryList" property="salesplan.country" ng-if = "!isEdit"
							id="country" ng-model="salesplan.country" name="country"
							form-name="localForm" friendly-name="country" disabled="TCFlag || LCFlag ||ACFlag"></selectivity>
						</div>
						
						<div class="col-md-5">
						<selectivity list="countryList" property="salesplan.country" ng-if = "isEdit"
							id="country" ng-model="salesplan.country" name="country"
							form-name="localForm" friendly-name="country" disabled = "true"></selectivity>
						</div>
					</div>
					
					<div class="form-group" ng-if="CCFlag">
					<label class="col-md-4 control-label">From Country<span
						style="color: red;">*</span></label>
					<div class="col-md-5">
						<selectivity list="countryList" property="salesplan.country" ng-if = "!isEdit"
							id="country" ng-model="salesplan.country" name="country"
							form-name="localForm" friendly-name="country" disabled="TCFlag || LCFlag ||ACFlag"></selectivity>
						</div>
						
						<div class="col-md-5">
						<selectivity list="countryList" property="salesplan.country" ng-if = "isEdit"
							id="country" ng-model="salesplan.country" name="country"
							form-name="localForm" friendly-name="country" disabled = "true"></selectivity>
						</div>
					</div>
					
					<!-- <div class="form-group">
								<label class="col-md-4 control-label">POL <span
									style="color: red;">*</span></label>
								<div class="col-md-5">
									<selectivity list="polList" property="salesplan.polregion" ng-if = "!isEdit && !ACFlag"
										id="polregion" data-ng-model="salesplan.polregion"
										name="polregion" validation="required"
										friendly-name="polregion"
										form-name="localForm" ></selectivity>
								</div>
								
								<div class="col-md-5">
									<selectivity list="polList" property="salesplan.polregion" ng-if = "isEdit && !ACFlag"
										id="polregion" data-ng-model="salesplan.polregion"
										name="polregion" validation="required"
										friendly-name="polregion"
										form-name="localForm" disabled = "true"></selectivity>
								</div>
								
								<div class="col-md-5" ng-if="ACFlag && !isEdit">
									<selectivity list="agentPortList" property="salesplan.polregion" 
										id="polregion" data-ng-model="salesplan.polregion"
										name="polregion" validation="required"
										friendly-name="polregion"
										form-name="localForm" ></selectivity>
								</div>
								
								<div class="col-md-5" ng-if="ACFlag && isEdit">
									<selectivity list="agentPortList" property="salesplan.polregion" 
										id="polregion" data-ng-model="salesplan.polregion"
										name="polregion" validation="required"
										friendly-name="polregion"
										form-name="localForm" disabled = "true"></selectivity>
								</div>
							</div> -->
							
							<div class="form-group">
							    <label class="col-md-4 control-label">POL <span style="color: red;">*</span></label>
							
							    <div class="col-md-5">
							        <selectivity list="polList" property="salesplan.polregion"
							            ng-show="!isEdit && !ACFlag"
							            id="polregion" ng-model="salesplan.polregion"
							            name="polregion" validation="required"
							            friendly-name="polregion"
							            form-name="localForm">
							        </selectivity>
							    </div>
							
							    <div class="col-md-5">
							        <selectivity list="polList" property="salesplan.polregion"
							            ng-show="isEdit && !ACFlag"
							            id="polregion" ng-model="salesplan.polregion"
							            name="polregion" validation="required"
							            friendly-name="polregion"
							            form-name="localForm" disabled="true">
							        </selectivity>
							    </div>
							
							    <div class="col-md-5">
							        <selectivity list="agentPortList" property="salesplan.polregion"
							            ng-show="ACFlag && !isEdit"
							            id="polregion" ng-model="salesplan.polregion"
							            name="polregion" validation="required"
							            friendly-name="polregion"
							            form-name="localForm">
							        </selectivity>
							    </div>
							
							    <div class="col-md-5">
							        <selectivity list="agentPortList" property="salesplan.polregion"
							            ng-show="ACFlag && isEdit"
							            id="polregion" ng-model="salesplan.polregion"
							            name="polregion" validation="required"
							            friendly-name="polregion"
							            form-name="localForm" disabled="true">
							        </selectivity>
							    </div>
							</div>
							
	
							<div class="form-group">
								<label class="col-md-4 control-label">Territory Code <span
									style="color: red;">*</span></label>
								<div class="col-md-5">
									<selectivity list="territoryList"
										property="salesplan.territoryCode" id="month" ng-if = "!isEdit"
										ng-model="salesplan.territoryCode" validation="required"
										name="territoryCode" form-name="localForm"
										friendly-name="Territory Code"></selectivity>

								</div>
								
								<div class="col-md-5">
									<selectivity list="territoryList"
										property="salesplan.territoryCode" id="month" ng-if = "isEdit"
										ng-model="salesplan.territoryCode" validation="required"
										name="territoryCode" form-name="localForm"
										friendly-name="Territory Code" disabled = "true"></selectivity>

								</div>
							</div>							
							
							
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">To Region <span
									style="color: red;">*</span></label>
								<div class="col-md-5">
									<selectivity list="regionlist1" property="salesplan.toRegion" ng-if = "!isEdit"
										id="toRegion" ng-model="salesplan.toRegion"
										validation="required" name="toRegion" form-name="localForm"
										friendly-name="toRegion"></selectivity>
								</div>
								
								<div class="col-md-5">
									<selectivity list="regionlist1" property="salesplan.toRegion" ng-if = "isEdit"
										id="toRegion" ng-model="salesplan.toRegion"
										validation="required" name="toRegion" form-name="localForm"
										friendly-name="toRegion" disabled = "true"></selectivity>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label">Month <span
									style="color: red;">*</span></label>
								<div class="col-md-5">
									<selectivity list="monthList" property="salesplan.month" ng-if = "!isEdit"
										id="month" ng-model="salesplan.month" validation="required"
										name="month" form-name="localForm" friendly-name="Month"></selectivity>
								</div>
								
								<div class="col-md-5">
									<selectivity list="monthList" property="salesplan.month" ng-if = "isEdit"
										id="month" ng-model="salesplan.month" validation="required"
										name="month" form-name="localForm" friendly-name="Month" disabled = "true"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Year <span
									style="color: red;">*</span></label>
								<div class="col-md-5">
									<selectivity list="yearList" property="salesplan.year" ng-if = "!isEdit"
										id="year" ng-model="salesplan.year" validation="required"
										name="year" form-name="localForm" friendly-name="Year"></selectivity>
								</div>
								
								<div class="col-md-5">
									<selectivity list="yearList" property="salesplan.year" ng-if = "isEdit"
										id="year" ng-model="salesplan.year" validation="required"
										name="year" form-name="localForm" friendly-name="Year" disabled = "true"></selectivity>
								</div>
							</div>
							
							
							
					</div>
					<div></div>
					</fieldset>
				</div>
		</div>
		
		<!--ALLOCATION STATR  -->
		<div class="table-responsive" >
		  <div class="panel-body">
				<div class="row" id="items">
						<table class="table table-striped b-t b-light" >
							<thead Style="z-index: 10;top: 0;position: sticky;">
								<tr>
									
									<th class="text-center first-col" style="width:1%;z-index: 1;left: 0;position: sticky;">Sales person<span
										style="color: red;"> </span>
									</th>
									
									<th class="text-center" ng-repeat="(trIndex,row) in podCodeList1">
										<span > {{row.pod}}</span>
									
									</th>
								</tr>
								<!-- <tr>
								<th style="width:1%;z-index: 1;left: 0;position: sticky;"></th>
									<th class="width_1" ng-repeat="(trIndex,row) in podCodeList1" style="padding: 0px; vertical-align: middle;">
										<table style="width: 100%" border="0">
										
											<tr>
											<td colspan=8 style="border: 0px; border-right: 1px solid #dddd; padding-right: 4px;width: 44%" class="text-center">QUANTITY
											
											</td>
											</tr>
										</table>
									</th>
									
									
								</tr> -->
								<tr>
								<th style="z-index: 1;left: 0;position: sticky;"></th>
									<th  ng-repeat="(trIndex,row) in podCodeList1" style="padding: 0px; vertical-align: middle;">
										<table style="width: 100%">
											<tr>
												<td style="width: 44%"><table >
										
											<tr>
											<td colspan=2 style="border: 0px;border-right: 1px solid #dddd;width: 60px" class="text-center">D20 </td>
											<td colspan=2 style="border: 0px;border-right: 1px solid #dddd;width: 60px" class="text-center">D40H</td>
											<td colspan=2 style="border: 0px;border-right: 1px solid #dddd;width: 60px" class="text-center">R40H</td>
											<td colspan=2 style="border: 0px;border-right: 1px solid #dddd; width: 65px" class="text-center">TEUS</td>
											</tr>
										</table></td>
												
											</tr>
										</table>
										
										
									</th>
								
									
								</tr> 
							</thead>
							 <tbody ng-repeat="(customercode,allocList) in allocationListCol" class="doi">
								<tr>
									<td class = "first-col" style="z-index: 1;left: 0;position: sticky;  background: #1c0669;  color :white;" >
										<div class="row">
											<div class="col-xs-18">
												
												 <label class="text-left "  style="width: 400px"
												data-ng-model="row.terrcode" name="terrcode{{trIndex}}">&nbsp;{{allocList[0].salesperson}}
											</label> 
													
											</div>
										</div>
									
									</td>
									
									<td ng-repeat="(trIndex,row) in allocList" style="padding: 0px;">
										<table style="">
											<tr>
											<td style="width: 100px"><input type="text" class="form-control"  style="width: 60px;"  disabled="true"
													data-ng-model="row.d20teus" name="d20teus{{index1}} " ng-change = "calTotalTues(row.customer, trIndex); calTotalRev(row.customer , trIndex);
													calTotalD20('d20teus' , trIndex); TotalLoadingD20(row.customer,trIndex,'d20teus'); replaceEmptyLiteral(row.customer, trIndex);varianceTotal()"
													 /></td>
											<td style="width: 100px"><input type="text" class="form-control" style="width: 60px;"  disabled="true"
													data-ng-model="row.d40teus" name="d40teus{{index1}} "  ng-change = "calTotalTues(row.customer, trIndex); 
													calTotalRev(row.customer , trIndex);calTotalD20('d40teus' , trIndex); TotalLoadingD20(row.customer,trIndex,'d40teus'); replaceEmptyLiteral(row.customer, trIndex);varianceTotal()"
													 /></td>
											<td style="width: 100px"><input type="text" class="form-control" style="width: 60px;"  disabled="true"
													data-ng-model="row.r40teus" name="r40teus{{index1}} "  ng-change = "calTotalTues(row.customer, trIndex); 
													calTotalRev(row.customer , trIndex);calTotalD20('r40teus' , trIndex); TotalLoadingD20(row.customer,trIndex,'r40teus'); replaceEmptyLiteral(row.customer, trIndex);varianceTotal()"
													 /></td>
											<td style="width: 100px"><input type="text" class="form-control"  style="width: 60px;"  disabled="true"
													data-ng-model="row.tottues" name="totteus{{index1}} " ng-change = "calTotalD20('totteus' , trIndex); TotalLoadingD20(row.customer,trIndex,'totteus'); replaceEmptyLiteral(row.customer, trIndex);varianceTotal()"
													 /></td>
											
											</tr>
										</table>
									</td>
								
								
								</tr>
								
								
									
							</tbody>  
							
						</table>
					</div>
				</div>
		</div>
		
		<!--ALLOCATION END  -->	
		
		<div class="table-responsive" >
		  <div class="panel-body" style="height:500px">
				<div class="row" id="items">
						<table class="table table-striped b-t b-light" >
							<thead Style="z-index: 10;top: 0;position: sticky;">
								<tr>
									<!-- <th colspan=1 class="width_1" style="text-align:center;">Select</th> -->
									<th class="text-center first-col" style="width:1%;z-index: 1;left: 0;position: sticky;">Customer<span
										style="color: red;"> </span>
									</th>
									
									<th class="text-center" ng-repeat="(trIndex,row) in podCodeList1">
										<span > {{row.pod}}</span>
									
									</th>
									<!-- <th class="text-center" >
										<span > TOTAL LOADING</span>
									
									</th> -->
										
								</tr>
								<tr>
								<th style="width:1%;z-index: 1;left: 0;position: sticky;"></th>
									<th class="width_1" ng-repeat="(trIndex,row) in podCodeList1" style="padding: 0px; vertical-align: middle;">
										<table style="width: 100%" border="0">
										
											<tr>
											<td colspan=4 style="border: 0px; border-right: 1px solid #dddd; padding-right: 4px;width: 28%" class="text-center">Outlook
											
											</td>
											
											<td colspan=4 style="border: 0px; border-right: 1px solid #dddd; padding-right: 4px;width: 36%" class="text-center">Cost
											
											</td>
											
											<td colspan=4 style="border: 0px;" class="text-center">Revenue
											</td>
											</tr>
										</table>
									</th>
									<!-- <th class="width_1"  style="padding: 0px; vertical-align: middle;">
										<table style="width: 100%" border="0">
										
											<tr>
											<td colspan=4 style="border: 0px; border-right: 1px solid #dddd; padding-right: 4px;width: 44%" class="text-center">Outlook
											
											</td>
											
											<td colspan=4 style="border: 0px;" class="text-center">Revenue
											</td>
											</tr>
										</table>
									</th> -->
									
								
									
								</tr>
								<tr>
								<th style="z-index: 1;left: 0;position: sticky;"></th>
									<th  ng-repeat="(trIndex,row) in podCodeList1" style="padding: 0px; vertical-align: middle;">
										<table style="width: 100%">
											<tr>
												<td style="width: 28%"><table >
										
											<tr>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 70px" class="text-center">D20</td>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 70px" class="text-center">D40H</td>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 70px" class="text-center">R40H</td>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd; width: 76px" class="text-center">TEUS</td>
											</tr>
												</table>
												</td>
												
												<td style="width: 36%">
												<table >
												<tr>
											
											
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 70px" class="text-center">D20</td>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 70px" class="text-center">D40H</td>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 70px" class="text-center">R40H</td>
											<td colspan=1 style="border: 0px;width: 100px" class="text-center">Total</td>
											</tr>
												</table>
												</td>
												
												<td><table >
										
											<tr>
											
											
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 70px" class="text-center"><input type="checkbox" ng-click="toggleSelection(value1,'d20',trIndex)" ng-model="value1" value =true />D20</td>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 70px" class="text-center"><input type="checkbox" ng-click="toggleSelection(value2,'d40',trIndex)" ng-model="value2" value =true />D40H</td>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 70px" class="text-center"><input type="checkbox" ng-click="toggleSelection(value3,'r40',trIndex)" ng-model="value3" value =true />R40H</td>
											<td colspan=1 style="border: 0px;width: 100px" class="text-center">USD</td>
											</tr>
										</table></td>
											</tr>
										</table>
										
										
									</th>
								<!-- 	
								<th >
								
								<table style="width: 100%">
											<tr>
												<td style="width: 44%"><table >
										
											<tr>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 60px" class="text-center">D20</td>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 60px" class="text-center">D40H</td>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 60px" class="text-center">R40H</td>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd; width: 65px" class="text-center">TEUS</td>
											</tr>
										</table></td>
												<td><table >
										
											<tr>
											
											
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 70px" class="text-center"><input type="checkbox" ng-click="toggleSelection(value1,'d20',trIndex)" ng-model="value1" value =true />D20</td>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 70px" class="text-center"><input type="checkbox" ng-click="toggleSelection(value2,'d40',trIndex)" ng-model="value2" value =true />D40H</td>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 70px" class="text-center"><input type="checkbox" ng-click="toggleSelection(value3,'r40',trIndex)" ng-model="value3" value =true />R40H</td>
											<td colspan=1 style="border: 0px;width: 100px" class="text-center">USD</td>
											</tr>
										</table></td>
											</tr>
										</table></th> -->
									
								</tr> 
							</thead>
							 <tbody ng-repeat="(customercode, oPortList) in outLookMap" class="doi">
								<tr>
									<td class = "first-col" style="z-index: 1;left: 0;position: sticky;  background: #1c0669;  color :white;" >
										<div class="row">
											<div class="col-xs-18">
												
												 <label class="text-left "  style="width: 400px"
												data-ng-model="row.customer" name="customer{{trIndex}}">&nbsp;{{oPortList[0].customerName}}
											</label> 
													
											</div>
										</div>
									
									</td>
									
									<td ng-repeat="(trIndex,row) in oPortList" style="padding: 0px;">
										<table style="">
											<tr>
											<td style="width: 100px"><input type="text" class="form-control"  style="width: 60px;"
													data-ng-model="row.d20teus" name="d20teus{{index1}} " ng-change = "calTotalTues(row.customer, trIndex); calTotalRev(row.customer , trIndex);
													calTotalD20('d20teus' , trIndex); TotalLoadingD20(row.customer,trIndex,'d20teus'); replaceEmptyLiteral(row.customer, trIndex);varianceTotal()"
													 /></td>
											<td style="width: 100px"><input type="text" class="form-control" style="width: 60px;"
													data-ng-model="row.d40teus" name="d40teus{{index1}} "  ng-change = "calTotalTues(row.customer, trIndex); 
													calTotalRev(row.customer , trIndex);calTotalD20('d40teus' , trIndex); TotalLoadingD20(row.customer,trIndex,'d40teus'); replaceEmptyLiteral(row.customer, trIndex);varianceTotal()"
													 /></td>
											<td style="width: 100px"><input type="text" class="form-control" style="width: 60px;"
													data-ng-model="row.r40teus" name="r40teus{{index1}} "  ng-change = "calTotalTues(row.customer, trIndex); 
													calTotalRev(row.customer , trIndex);calTotalD20('r40teus' , trIndex); TotalLoadingD20(row.customer,trIndex,'r40teus'); replaceEmptyLiteral(row.customer, trIndex);varianceTotal()"
													 /></td>
											<td style="width: 100px"><input type="text" class="form-control"  style="width: 60px;"
													data-ng-model="row.totteus" name="totteus{{index1}} " ng-change = "calTotalD20('totteus' , trIndex); TotalLoadingD20(row.customer,trIndex,'totteus'); replaceEmptyLiteral(row.customer, trIndex);varianceTotal()"
													 /></td>
													 
													 
													 	 
													 
											<td style="width: 100px" >						 
													 <input type="text" class="form-control" style="width: 70px;" 
													data-ng-model="row.costd20 " name="costd20{{index1}}" 												
														 ng-change = "calCostTotal(row.customer, trIndex);calTotalD20('costd20' , trIndex); TotalLoadingD20(row.customer,trIndex,'costd20');
													 replaceCostEmptyLiteral(row.customer, trIndex)"											 
													 />
													 </td>
											<td style="width: 100px" >												  
													  <input type="text" class="form-control" style="width: 70px;"
													data-ng-model="row.costd40" name="costd40{{index1}} " 
													ng-change = "calCostTotal(row.customer, trIndex);calTotalD20('costd40' , trIndex); TotalLoadingD20(row.customer,trIndex,'costd40');
													replaceCostEmptyLiteral(row.customer, trIndex)"
													 />													  
													  </td>
											<td style="width: 100px">												 
													<input type="text" class="form-control" style="width: 70px;"
													data-ng-model="row.costr40" name="costr40{{index1}} " 													
													 ng-change = "calCostTotal(row.customer, trIndex);calTotalD20('costr40' , trIndex); TotalLoadingD20(row.customer,trIndex,'costr40');
													 replaceCostEmptyLiteral(row.customer, trIndex)"
													 />													 
													 </td>
											<td style="width: 100px" > <input type="text" class="form-control" style="width: 100px;"
													data-ng-model="row.costtotrev" name="costtotrev{{index1}} " 																									
													ng-change = " calTotalD20('costtotrev' , trIndex); TotalLoadingD20(row.customer,trIndex,'costtotrev');replaceCostEmptyLiteral(row.customer, trIndex)"
													 /></td>
													
													
													 
													 
											<td style="width: 100px" ><input type="text" class="form-control" style="width: 70px;" ng-if="row.customer =='Total'"   disabled="true"/>
													 
													 <input type="text" class="form-control" style="width: 70px;" ng-if="row.customer !='Total'"
													data-ng-model="row.d20" name="d20{{index1}} "  ng-change = "calTotalRev(row.customer , trIndex);
													calTotalD20('d20' , trIndex); TotalLoadingD20(row.customer,trIndex,'d20'); replaceEmptyLiteral(row.customer, trIndex);"
													 />
													 </td>
											<td style="width: 100px" ><input type="text" class="form-control" style="width: 70px;" ng-if="row.customer =='Total'" disabled="true"/>
													  
													  <input type="text" class="form-control" style="width: 70px;" ng-if="row.customer !='Total'"
													data-ng-model="row.d40" name="d40{{index1}} "  ng-change = "calTotalRev(row.customer , trIndex);calTotalD20('d40' , trIndex); TotalLoadingD20(row.customer,trIndex,'d40'); replaceEmptyLiteral(row.customer, trIndex);"
													  />
													  
													  </td>
											<td style="width: 100px"><input type="text" class="form-control" style="width: 70px;" ng-if="row.customer =='Total'" disabled="true"/>
													 
													 <input type="text" class="form-control" style="width: 70px;" ng-if="row.customer !='Total'"
													data-ng-model="row.r40" name="r40{{index1}} "  ng-change = "calTotalRev(row.customer , trIndex);calTotalD20('r40' , trIndex); TotalLoadingD20(row.customer,trIndex,'r40'); replaceEmptyLiteral(row.customer, trIndex);"
													 />
													 
													 </td>
											<td style="width: 100px" > <input type="text" class="form-control" style="width: 100px;"
													data-ng-model="row.totrev" name="teus1{{index1}} " ng-change = "calTotalD20('totrev' , trIndex); TotalLoadingD20(row.customer,trIndex,'totrev'); replaceEmptyLiteral(row.customer, trIndex);"
													 /></td>
											</tr>
										</table>
									</td>
								
								
								</tr>
									
							</tbody>  
							
						</table>
					</div>
				</div>
		
			<br> <br> <br>
		</div>
		
		
		
		
	
		
		<br>

		<div class="form-actions">
			<div class="row">
				<div class="col-md-12">
					<button class="btn btn-success" type="button" ng-if="!isEdit && !saveflag"
						class="btn btn-success" ng-click="save(localForm,salesplan,outLookMap)">
						<i class="fa fa-save"></i> Save

					</button>
					<button class="btn btn-success" type="button" ng-if="isEdit"
						class="btn btn-success" ng-click="update(localForm,salesplan,outLookMap)">
						<i class="fa fa-save"></i> Update
					</button>

					<button class="btn btn-danger" type="reset" class="btn btn-success"
						ng-click="cancel()">
						<i class="fa fa-close"></i> Back
					</button>
				</div>
			</div>
		</div>
		</form>
		
		
		
		
		 <div class="LoadingIndicator" style="display: none;">
		<div id="loading-bar-spinner">
			<div class="cg-busy-default-sign">
				<div class="cg-busy-default-spinner">
					<div class="bar1"></div>
					<div class="bar2"></div>
					<div class="bar3"></div>
					<div class="bar4"></div>
					<div class="bar5"></div>
					<div class="bar6"></div>
					<div class="bar7"></div>
					<div class="bar8"></div>
					<div class="bar9"></div>
					<div class="bar10"></div>
					<div class="bar11"></div>
					<div class="bar12"></div>
				</div>
				<div class="cg-busy-default-text ng-binding">Loading...</div>
			</div>
		</div>
	</div>
	</div>
</div>


array = [];
array[i] = res.data.value
array[i] = res.data.value1


<script type="text/ng-template" id="fileModal">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFileon(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
<button class="btn btn-success" type="button" ng-click="importesales()">
        <span class="fa fa-file-excel-o"> </span> Download
        <a id="impProfile" stype="display:none"
					href="filePath/Territory_Sales_Import.xlsx" download="Territory_Sales_Import.xlsx"></a>
       </button>
   <button class="btn btn-info" type="button" ng-click="uploadexcelList()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog('imp')">Cancel</button>
  </div>
 </script>
 
 
 <script type="text/ng-template" id="editModal">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFileEdit(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
<button class="btn btn-success" type="button" ng-click="editExcelList()">
        <span class="fa fa-file-excel-o"> </span> Download
        <a id="editupload" stype="display:none"
					href="filePath/Territory_Sales_Edit.xlsx" download="Territory_Sales_Edit.xlsx"></a>
       </button>
   <button class="btn btn-info" type="button" ng-click="uploadEditexcelList()">OK</button>
   <button class="btn btn-danger" ng-click="closeEditDialog()">Cancel</button>
  </div>
 </script>

