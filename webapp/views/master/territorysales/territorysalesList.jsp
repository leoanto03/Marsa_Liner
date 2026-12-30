<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
	
<style>
.nav-tabs>li.active>a, .nav-tabs>li.active>a:hover, .nav-tabs>li.active>a:focus
	{
	color: white !important;;
	background-color: #1c0669 !important;;
}

.nav-tabs>li>a {
    color: #555 !important;
    background-color: #fff !important;
}


table {
	font-family: arial, sans-serif;
	border-collapse: collapse;
	width: 100%;
	font-size: 15px;
}

#tablabel {
padding-left: 110px;
    font-size: initial;
    font-weight: bold;
}
 
 .loctab2 .table>thead>tr>th {
	padding: 8px 70px 8px 15px;
	background: #1c0669 !important;
	color: #fff;
	font-size: 15px;
}
 
.table>thead>tr>th {
	padding: 8px 15px 8px 15px;
	background: #1c0669 !important;
	color: #fff;
	font-size: 15px;
}
.HeaderFreeze>thead {
     position: sticky;
     z-index: 20;
    top: 0px;
    left: 0px;
 
}
.HeaderFreeze .first-col {
 position:sticky;
  left:0;
  z-index:1;
  }
  
  .HeaderFreeze  .second-col{
  position:sticky;
  left:100px;
  z-index:1;
 } 
  

.tableFixed{

    overflow-y: scroll;
    table-layout: fixed;
    width: auto;
    height: 400px;
}
td, th {
	border: 1px solid #dddddd;
	text-align: left;
	padding: 8px;
	font-size: 15px;
}

.dtltable>thead>tr>th {
	background: #1c0669 !important;
}

.table>tbody>tr>td, .table>tfoot>tr>td {
	font-size: 15px;
}

table tbody th  tr {
	font-weight: 100;
	font-style: italic;
	text-align: left;
	position: relative;

}
#addBut {
	padding: 3px 14px 3px;
	background-color: #f6f8f8;;
	border-color: #1c0669;
	cursor: pointer;



</style>
	
<div class="breadcrumb-wrapper ng-scope">
	<!-- <div class="panel-heading panel-heading-form font-bold"> -->
	<div class="panel panel-default panel-default-list" st-persist="territoryTable"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		
		<tabset> <tab heading="Territory Outlook List" >
		<div class="row "style="padding-top: 8px;">

     
      
         <div class="col-md-3"  >
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;">From Region <span
									style="color: red;">*</span></label>
       <div class="col-md-7">
      <selectivity list="regionlist" property="territory.region" id="region"
										ng-model="territory.region" validation="required" name="region"
										friendly-name="Region" disabled="TCFlag || LCFlag || CCFlag || ACFlag"></selectivity>
       </div>
      </div>
     </div> 
     
     
     
       <div class="col-md-3"   >
      <!-- <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;"> Country <span
									style="color: red;">*</span></label>
       <div class="col-md-7">
     <selectivity list="countryList" property="territory.country"
										id="country" ng-model="territory.country" data-toggle="tooltip" title="Please Enter Country"
										name="country"	
										></selectivity>   </div>
      </div> -->
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;">To Region</label>
       <div class="col-md-7">
      <selectivity list="toRegionList" property="territory.toRegion" id="toRegion"
										ng-model="territory.toRegion" validation="required" name="toRegion"
										friendly-name="toRegion"></selectivity>
       </div>
      </div>
     </div> 
  		<div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;">Territory Code <span
									style="color: red;">*</span></label>
       <div class="col-md-7">
       		<selectivity list="territoryList" property="territory.territoryCode" id="territoryCode"
										ng-model="territory.territoryCode"  name="territoryCode"
									friendly-name="territoryCode" disabled="TCFlag"></selectivity>
       </div>
      </div>
     </div>
     
     
      <div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;">Year <span
									style="color: red;">*</span></label>
       <div class="col-md-7">
       		<selectivity list="yrList" property="territory.year" id="year"
										ng-model="territory.year"  name="year"
									friendly-name="year"></selectivity>
       </div>
      </div>
     </div>
    
    
    
     
     <div class="col-md-3" style="padding-top: 10px;">
      <div class="form-group">
       <label class="col-md-5 control-label">Month <span
									style="color: red;">*</span></label>
       <div class="col-md-7">
       		<!-- <select  class="form-control" id="monthID" multiple="multiple" name="month"
											ng-model="territory.monthy"
											ng-options="option.text for option in monList"
											friendly-name="monthID"  ng-change="monFilt(territory)"  data-dropdownmultiselect>
  										</select> -->
  										<selectivity list="monList" property="territory.month" id="month"
										ng-model="territory.month"  name="month"
									friendly-name="month"></selectivity>
  										
  										
       </div>
      </div>
     </div>
     
     <div class="col-md-3" style="padding-top: 10px;">
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;">Type <span
									style="color: red;">* (For Export to Excel)</span></label>
       <div class="col-md-7">
       		<selectivity list="typeList" property="territory.type" id="type"
										ng-model="territory.type"  name="type"
									friendly-name="type"></selectivity>
       </div>
      </div>
     </div>
     
     
     <br>     <br>
          <br>
     
     
    
          <br>
    
      <br>
      
      <div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" 
								class="btn btn-success"
								ng-click="search(territory)">
								<i class="fa fa-save"></i> Search

							</button>
							
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-primary" type="button" ng-click="exportExcelmain()">
        <span class="fa fa-file-excel-o"> </span> Export to Excel 
        <a id="customerProfile" stype="display:none"
					href="filePath/Territory_Sales_sheet.xlsx" download="Territory_Sales_sheet.xlsx"></a>
       </button>
       </security:authorize>
							
						<button class="btn btn-info" type="button"
								data-ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							</div>
					</div>
				</div>
     
     </div>
     
		
		
		<div class="panel-body padding-10">
			<div class="table-responsive" style=" border: 1px solid #CCC;">
				<table 
					class="table table-striped b-t b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head" style="background-color: #e2e2e2;">
						<tr>
							<th class="sorting width_10" st-sort="tsCode">Territory Sales Code</th>
							<th class="sorting width_10" st-sort="region">From Region</th>
						 <th class="sorting width_10" st-sort="toRegion">To Region</th>
 							<th class="sorting width_10" st-sort="territoryCode">Territory Code</th>
							<th class="sorting width_10" st-sort="territoryPerson">Month</th>
							<th class="sorting width_10" st-sort="description">Year </th>
							<th class="width_5 text-center table-heading">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							data-ng-repeat="territory in displayedCollection">
							<td class="sorting"><a ng-click="viewTerriCo(territory.territoryCode)">
								
								<security:authorize access="hasRole('F65427_${view}')"> 
								 <span tooltip="{{territory.tsCode}}" class="tool-tip-span font-blue">
								 {{territory.tsCode}}</span>
								 </security:authorize>
								  </a></td>
							
							<td class="sorting"><a ng-click="regionView(territory.region)">
							<security:authorize access="hasRole('F65427_${view}')">
							<span tooltip="{{territory.region}}" class="tool-tip-span font-blue">{{territory.region}}</span>
							</a>
							 </security:authorize>
							 </td>
							 
							 	<td class="sorting"><a ng-click="countryView(territory.country)">
								
								<security:authorize access="hasRole('F65427_${view}')"> 
								 <span tooltip="{{territory.toRegion}}" class="tool-tip-span font-blue">{{territory.toRegion}}</span>
								 </security:authorize>
								  </a></td>
							<td class="sorting">{{territory.territorycode}}</td>
							<td class="sorting">{{territory.month}}</td>
							<td class="sorting">{{territory.year}}</td>
							
							<td class=" td-actions text-center">
							
							<%-- <security:authorize
									access="hasRole('F6300_${modify}')">
							 --%>		<!-- <span><i class="fa  fa-pencil text-success text" data-toggle="tooltip" title="Edit"
										data-ng-click="editRow(territory.tsCode)"></i> </span> -->
								<%-- </security:authorize>  --%>
								
								<span ng-if="RCFlag ==true"><i class="fa  fa-pencil text-success text" data-toggle="tooltip" title="Edit"
										data-ng-click="editRow(territory.tsCode,territory)"></i> </span>
								
								<span ng-if="RCFlag !=true && territory.monthFlag==true"><i class="fa  fa-pencil text-success text" data-toggle="tooltip" title="Edit"
										data-ng-click="editRow(territory.tsCode,territory)"></i> </span>
												
								<span ng-if="RCFlag !=true && territory.hourFlag==true"><i class="fa  fa-pencil text-success text" data-toggle="tooltip" title="Edit"
										data-ng-click="editRow(territory.tsCode,territory)"></i> </span>
										
								<security:authorize
									access="hasRole('F65427_${modify}')">
									<span> <i class="fa fa-trash-o text-danger-dker text" data-toggle="tooltip" title="Delete"
										data-ng-click="deleteRow(territory.tsCode)"></i>
									</span>
								</security:authorize> 
								
								
								<span ng-if="RCFlag !=true"><i class="fa fa-lock" data-toggle="tooltip" title="Request for Edit"
										data-ng-click="request(territory.tsCode)" ></i> </span>
										
								<span ng-if="RCFlag==true && territory.requestedFlag==true && territory.approvedFlag==false">
								   <i class="fa fa-check" style="color: green;" data-toggle="tooltip" title="Approve"
									  data-ng-click="approve(territory.tsCode)"></i> </span>
								
								</td>
								
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list" style="padding:0px;">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>

		</tab>
		
		
		
		<tab heading="Territory Summary - I" ng-click="terrSummaryI()">
		
		<div class="row "style="padding-top: 8px;">

     
      
         <div class="col-md-3"  >
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;">From Region <span
									style="color: red;">*</span></label>
       <div class="col-md-7">
      <selectivity list="regionlist" property="territory.regionTs1" id="region"
									ng-model="territory.regionTs1" name="regionTs1" validation="required"
									friendly-name="Region" disabled="TCFlag ||LCFlag || CCFlag || ACFlag"></selectivity>
       </div>
      </div>
     </div> 
     
     
     
       <div class="col-md-3"   >
     
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;">Country
       <span style="color: red;">*</span></label>
       <div class="col-md-7">
      <selectivity list="countryList" property="territory.countryTs1"
										id="country" ng-model="territory.countryTs1" 
										data-toggle="tooltip" title="Please Enter Country"  validation="required"
										name="countryTs1" friendly-name="Country" disabled="TCFlag || LCFlag || ACFlag">
							</selectivity>  
       </div>
      </div>
     </div> 
  		<div class="col-md-3" ng-if="!ACFlag">
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;" >POL(Port)<span
									style="color: red;">*</span></label>
       <div class="col-md-7">
       		<selectivity list="polList" property="territory.polregionTs1" 
										id="polregion" data-ng-model="territory.polregionTs1"  validation="required"
										name="polregionTs1" 
										friendly-name="polregion"
										form-name="localForm" ></selectivity>
       </div>
      </div>
     </div>
     
     <div class="col-md-3" ng-if="ACFlag">
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;" >POL(Port)<span
									style="color: red;">*</span></label>
       <div class="col-md-7">
       		<selectivity list="polList" property="territory.polregionTs1" 
										id="polregion" data-ng-model="territory.polregionTs1"  validation="required"
										name="polregionTs1" 
										friendly-name="polregion"
										form-name="localForm" disabled="  LCFlag"></selectivity>
       </div>
      </div>
     </div>
     
     
      <div class="col-md-3">
      <div class="form-group">
        <label class="col-md-5 control-label" style="    padding-top: 7px;">Territory Code </label>
       <div class="col-md-7">
       		<selectivity list="territoryList" property="territory.territoryCodeTs1" id="territoryCode"
										ng-model="territory.territoryCodeTs1"  name="territoryCodeTs1"
									friendly-name="territoryCode" disabled="TCFlag"></selectivity>
       </div>
      </div>
     </div>
    
    
    
		     	
		     	<div class="col-md-3" style="padding-top: 2px;">
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;">Year<span style="color: red;">*</span></label>
       <div class="col-md-7"  style="    padding-top: 2%;">
       		<selectivity list="yrList" property="territory.yearTs1" id="year"
										ng-model="territory.yearTs1"  name="yearTs1"  validation="required"
									friendly-name="year"></selectivity>
       </div>
      </div>
     </div>
    
    
    
     
     <div class="col-md-3" style="padding-top: 3px;">
      <div class="form-group">
       <label class="col-md-5 control-label" style="padding-top: 7px;">Month<span style="color: red;">*</span> </label>
       <div class="col-md-7" style="    padding-top: 2%;">
       		<!-- <select  class="form-control" id="monthID" multiple="multiple" name="month"
											ng-model="territory.monthy"
											ng-options="option.text for option in monList"
											friendly-name="monthID"  ng-change="monFilt(territory)"  data-dropdownmultiselect>
  										</select> -->
  										<selectivity list="monList" property="territory.monthTs1" id="month"
										ng-model="territory.monthTs1"  name="monthTs1"  validation="required"
									friendly-name="month"></selectivity>
  										
  										
       </div>
      </div>
     </div>
     
     <br>     <br>
          <br>
     
     
    
          <br>
    
      <br>
      
      <div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-primary" type="button" ng-click="TerritorySummexportExcelNew()">
        <span class="fa fa-file-excel-o"> </span> Export to Excel 
        <a id="summaryProfile" stype="display:none"
					href="filePath/Territory_Summary_sheet_I.xlsx" download="Territory_Summary_sheet_I.xlsx"></a>
       </button>
       </security:authorize> 
							
							<button class="btn btn-info" type="button"
								data-ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							
							<button class="btn btn-danger" type="button" data-ng-click="view()">
								<i class="fa fa-bars"></i> LOGIC
							</button>
							</div>
					</div>
				</div>
     
     </div>
		
		
		
		
		
		
		
		
		
		
		
			
		     	
     
    
     

		
		<!-- <div class="table-responsive"  >
		  <div class="panel-body"  style="height:377px">
				<div class="row" id="items">
						<table class="table table-striped b-t b-light" >
							<thead Style="z-index: 10;top: 0;position: sticky;">
								<tr>
									<th colspan=1 class="width_1" style="text-align:center;">Select</th>
									<th class="text-center first-col"  style="width:1%;z-index: 1;left: 0;position: sticky;">Customer<span
										style="color: red;"> </span>
									</th>
									
									<th class="text-center" ng-repeat="(trIndex,row) in podCodeList1">
										<span > {{row.pod}}</span>
									
									</th>
									<th class="text-center" >
										<span > TOTAL LOADING</span>
									
									</th>
										
								</tr>
								<tr>
								<th style="width:1%;z-index: 1;left: 0;position: sticky;"></th>
									<th class="width_1" ng-repeat="(trIndex,row) in podCodeList1" style="padding: 0px; vertical-align: middle;">
										<table style="width: 100%" border="0">
										
											<tr>
											<td colspan=4 style="border: 0px; border-right: 1px solid #dddd; padding-right: 4px;width: 45%" class="text-center">Outlook
											
											</td>
											
											<td colspan=4 style="border: 0px;" class="text-center">Revenue
											</td>
											</tr>
										</table>
									</th>
									<th class="width_1"  style="padding: 0px; vertical-align: middle;">
										<table style="width: 100%" border="0">
										
											<tr>
											<td colspan=4 style="border: 0px; border-right: 1px solid #dddd; padding-right: 4px;width: 44%" class="text-center">Outlook
											
											</td>
											
											<td colspan=4 style="border: 0px;" class="text-center">Revenue
											</td>
											</tr>
										</table>
									</th>
									
								
									
								</tr>
								<tr>
								<th style="z-index: 1;left: 0;position: sticky;"></th>
									<th  ng-repeat="(trIndex,row) in podCodeList1" style="padding: 0px; vertical-align: middle;">
										<table style="width: 100%" >
											<tr>
												<td style="width: 45%"><table >
										
											<tr>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 204px" class="text-center">D20</td>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 200px" class="text-center">D40H</td>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 219px" class="text-center">R40H</td>
											<td colspan=1 style="border: 0px; width: 100px" class="text-center">TEUS</td>
											</tr>
										</table></td>
												<td><table >
										
											<tr>
											
											
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 71px" class="text-center">D20</td>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 83px" class="text-center">D40H</td>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 80px" class="text-center">R40H</td>
											<td colspan=1 style="border: 0px;width: 100px" class="text-center">USD</td>
											</tr>
										</table></td>
											</tr>
										</table>
										
										
									</th>
							
									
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
											<td style="width: 100px;"><input type="text" class="form-control"  style="width: 60px;background-color: white"
													data-ng-model="row.d20teus" name="d20teus{{index1}} " disabled=true
													 />{{row.outlookd20}}</td>
											<td style="width: 100px;"><input type="text" class="form-control" style="width: 60px;background-color: white"
													data-ng-model="row.d40teus" name="d40teus{{index1}} "  disabled=true
													 />{{row.outlookd40 }}</td>
											<td style="width: 100px;"><input type="text" class="form-control" style="width: 60px;background-color: white"
													data-ng-model="row.r40teus" name="r40teus{{index1}} "  disabled=true
													 />{{row.outlookr40}}</td>
											<td style="width: 100px;"><input type="text" class="form-control"  style="width: 60px;background-color: white"
													data-ng-model="row.totteus" name="totteus{{index1}} " disabled=true
													 />{{row.outlooktotteus}}</td>
											<td style="width: 100px;"><input type="text" class="form-control" style="width: 87px;background-color: white"
													data-ng-model="row.d20" name="d20{{index1}} "  disabled=true
													 />{{row.d20}}</td>
											<td style="width: 100px"><input type="text" class="form-control" style="width: 87px;background-color: white"
													data-ng-model="row.d40" name="d40{{index1}} "  disabled=true
													 />{{row.d40}}</td>
											<td style="width: 100px;"><input type="text" class="form-control" style="width: 87px;background-color: white"
													data-ng-model="row.r40" name="r40{{index1}} "   disabled=true/>{{row.r40}}</td>
											<td style="width: 100px;"><input type="text" class="form-control" style="width: 100px;background-color: white"
													data-ng-model="row.totrev" name="totrev{{index1}} " disabled=true 
													 />{{row.totrev}}</td>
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
		 -->

</tab>
		
		<tab heading="Territory Summary - II" ng-click="terrSummII()">
			<div class="row "style="padding-top: 8px;">

     
      
		       <div class="col-md-3"  >
				      <div class="form-group">
				       <label class="col-md-5 control-label" style="    padding-top: 7px;">
				       		From Region </label>
				       <div class="col-md-7">
				      <selectivity list="regionlist" property="territory.region" id="region"
									ng-model="territory.region" validation="required" name="region"
									friendly-name="Region" disabled="TCFlag || LCFlag || CCFlag || ACFlag"></selectivity>
				       </div>
				      </div>
		     	</div> 
		       <div class="col-md-3"   >
				      <div class="form-group">
				       <label class="col-md-5 control-label" style="padding-top: 7px;">
				        Country </label>
				       <div class="col-md-7">
				     		<selectivity list="countryList" property="territory.country"
										id="country" ng-model="territory.country" 
										data-toggle="tooltip" title="Please Enter Country"
										name="country" disabled="TCFlag || LCFlag  || ACFlag">
							</selectivity>   
						</div>
				      </div>
		     	</div> 
		     	
		     		 <div class="col-md-3"   ng-if="!ACFlag"  >
				     <div class="form-group">
								<label class="col-md-5 control-label">POL(Port) </label>
								
								<div class="col-md-7">
									<selectivity list="polList" property="territory.polregionTs2" 
										id="polregion" data-ng-model="territory.polregion"
										name="polregionTs2" validation="required"
										friendly-name="polregion"
										form-name="localForm" ></selectivity>
								</div>
				</div>
		     	</div> 
		     	
		     	<div class="col-md-3"   ng-if="ACFlag"  >
				     <div class="form-group">
								<label class="col-md-5 control-label">POL(Port) </label>
								
								<div class="col-md-7">
									<selectivity list="polList" property="territory.polregionTs2" 
										id="polregion" data-ng-model="territory.polregion"
										name="polregionTs2" validation="required"
										friendly-name="polregion"
										form-name="localForm"></selectivity>
								</div>
				</div>
		     	</div> 
		     	
		     	<div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;">Territory Code </label>
       <div class="col-md-7">
       		<selectivity list="territoryList" property="territory.territoryCode" id="territoryCode"
										ng-model="territory.territoryCode"  name="territoryCode"
									friendly-name="territoryCode" disabled="TCFlag"></selectivity>
       </div>
      </div>
     </div>   
     
     
		      
		     	
		     	<div class="col-md-3" style="padding-top: 3px;">
      <div class="form-group">
       <label class="col-md-5 control-label" style="padding-top: 7px;">Year</label>
       <div class="col-md-7">
       		<selectivity list="yrList" property="territory.year" id="year"
										ng-model="territory.year"  name="year"
									friendly-name="year"></selectivity>
       </div>
      </div>
     </div>
    
    
    
     
     <div class="col-md-3" style="padding-top: 3px;">
      <div class="form-group">
       <label class="col-md-5 control-label" style="padding-top: 7px;">Month </label>
       <div class="col-md-7">
       		<!-- <select  class="form-control" id="monthID" multiple="multiple" name="month"
											ng-model="territory.monthy"
											ng-options="option.text for option in monList"
											friendly-name="monthID"  ng-change="monFilt(territory)"  data-dropdownmultiselect>
  										</select> -->
  										<selectivity list="monList" property="territory.month" id="month"
										ng-model="territory.month"  name="month"
									friendly-name="month"></selectivity>
  										
  										
       </div>
      </div>
     </div>
    
     
     
     <br>     <br>
          <br>
     
     
    
          <br>
    
      <br>
      
      <div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" 
								class="btn btn-success"
								ng-click="territorySummarySearch(territory)">
								<i class="fa fa-save"></i> Search

							</button>
						
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-primary" type="button" ng-click="TerritorySummaryexportExcel()">
        <span class="fa fa-file-excel-o"> </span> Export to Excel 
        <a id="customerProfile" stype="display:none"
					href="filePath/Territory_Summary_sheet.xlsx" download="Territory_Summary_sheet.xlsx"></a>
       </button>
       </security:authorize> 
							
						<button class="btn btn-info" type="button"
								data-ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							
							<button class="btn btn-danger" type="button" data-ng-click="view()">
								<i class="fa fa-bars"></i> LOGIC
							</button>
							</div>
					</div>
				</div>
     
     </div>
     

		<div class="table-responsive tableFixed" style="border: 1px solid #CCC;height:366px;">
			<div class="panel-body" style="width: 170%;">
				<div class="row" id="items">
					<table class="table table-striped b-t b-light HeaderFreeze" style="	display: contents;">
						<thead >
							<tr>
								<th colspan=2 class="width_5 text-center first-col">SUMMARY</th>
								<th colspan=8 class="width_5 text-center">Far East</th>
								<th colspan=8 class="width_5 text-center">SOUTH EAST ASIA</th>
								<th colspan=8 class="width_5 text-center">SOUTH ASIA</th>
								<th colspan=8 class="width_5 text-center">MIDDLE  EAST</th>
								<th colspan=8 class="width_5 text-center">REDSEA</th>
								<th colspan=8 class="width_5 text-center">EAST AFRICA</th>
								<th colspan=8 class="width_5 text-center">MEDITERRANEAN</th>
								<th colspan=8 class="width_5 text-center">TOTAL LOADING</th> 

							</tr>

							<tr>

								<th colspan=2 class="width_5 text-center first-col"  style="    border: #d0dada;"></th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>								


							</tr>
 
							<tr>
								<th colspan=2 class="width_5 text-center first-col">Customer</th>
								
								
							
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>

							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objTranslationItem) in getTerritorySummaryList">
								
								<td  class="width_5 first-col " colspan=2 style = " background: #1c0669;  color :white;"  >
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="left"
												style="color: white;">{{objTranslationItem.custcode}}</label>

										</div>
										
										
									</div> 
									
								</td>
							
								

								
								
								<td class="width_5" >
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.naod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.naod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.naor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.naotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.nard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.nard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.narr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.narusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.seaod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.seaod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.seaor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.seaotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.seard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.seard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.searr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.searusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
								
								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.saod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.saod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.saor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.saotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.sard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.sard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.sarr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.sarusd}}
											</label>

										</div>
									</div>
									
								</td>
								
				<!-- <middleEastAsia>	 -->					
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.meod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.meod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.meor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.meotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.merd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.merd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.merr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.merusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
					<!-- <RedSea>	 -->
					
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.rsod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.rsod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.rsor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.rsotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.rsrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.rsrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.rsrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.rsrusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							<!-- <EastAfrica>	 -->
							<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.eaod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.eaod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.eaor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.eaotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.eard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.eard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.earr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.earusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								<!-- Mediterrian -->
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.medod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.medod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.medor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.medotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.medrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.medrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.medrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.medrusd}}
											</label>

										</div>
									</div>
									
								</td>
								
					<!-- <--totalLoading> -->			
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.totlod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.totlod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.totlor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.totlotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.totlrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.totlrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.totlrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objTranslationItem.totlrusd}}
											</label>

										</div>
									</div>
									
								</td>		
								
							</tr>
							
							<tr  style = " background: #1c0669;  color :white;">
							
							<!-- <td colspan="2" class="width_5 first-col">Total </td> -->
							
							<td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="left"
												style="color: white;">Total</label>

										</div>
										
										
									</div> 
									
								</td>
							<td class="text-center"></td>
							<td class="text-center">{{totalNAOd20}}</td>
						    <td class="text-center">{{totalNAOd40h}}</td>
						    <td class="text-center">{{totalNAOr40h}}</td>
						    <td class="text-center">{{totalNAOtues}}</td>
 						    <td class="text-center">{{totalNArd20}}</td>
						    <td class="text-center">{{totalNArd40h}}</td>
						    <td class="text-center">{{totalNArr40h}}</td>
						    <td class="text-center">{{totalNArusd}}</td>
						    
						    
						    

						    
 						   <td class="text-center">{{totalSEAOd20}}</td>
						    <td class="text-center">{{totalSEAOd40h}}</td>
						    <td class="text-center">{{totalSEAOr40h}}</td>
						    <td class="text-center">{{totalSEAOtues}}</td>
 						    <td class="text-center">{{totalSEArd20}}</td>
						    <td class="text-center">{{totalSEArd40h}}</td>
						    <td class="text-center">{{totalSEArr40h}}</td>
						    <td class="text-center">{{totalSEArusd}}</td>
						    
						    
						       <td class="text-center">{{totalSAOd20}}</td>
						    <td class="text-center">{{totalSAOd40h}}</td>
						    <td class="text-center">{{totalSAOr40h}}</td>
						    <td class="text-center">{{totalSAOtues}}</td>
 						    <td class="text-center">{{totalSArd20}}</td>
						    <td class="text-center">{{totalSArd40h}}</td>
						    <td class="text-center">{{totalSArr40h}}</td>
						    <td class="text-center">{{totalSArusd}}</td>
						    
						    
						     <td class="text-center">{{totalMEOd20}}</td>
						    <td class="text-center">{{totalMEOd40h}}</td>
						    <td class="text-center">{{totalMEOr40h}}</td>
						    <td class="text-center">{{totalMEOtues}}</td>
 						    <td class="text-center">{{totalMErd20}}</td>
						    <td class="text-center">{{totalMErd40h}}</td>
						    <td class="text-center">{{totalMErr40h}}</td>
						    <td class="text-center">{{totalMErusd}}</td>
						    
						    
						   	<td class="text-center">{{totalRSOd20}}</td>
						    <td class="text-center">{{totalRSOd40h}}</td>
						    <td class="text-center">{{totalRSOr40h}}</td>
						    <td class="text-center">{{totalRSOtues}}</td>
 						    <td class="text-center">{{totalRSrd20}}</td>
						    <td class="text-center">{{totalRSrd40h}}</td>
						    <td class="text-center">{{totalRSrr40h}}</td>
						    <td class="text-center">{{totalRSrusd}}</td>
						    						    
                            <td class="text-center">{{totalEAOd20}}</td>
						    <td class="text-center">{{totalEAOd40h}}</td>
						    <td class="text-center">{{totalEAOr40h}}</td>
						    <td class="text-center">{{totalEAOtues}}</td>
 						    <td class="text-center">{{totalEArd20}}</td>
						    <td class="text-center">{{totalEArd40h}}</td>
						    <td class="text-center">{{totalEArr40h}}</td>
						    <td class="text-center">{{totalEArusd}}</td>
						    
						    <td class="text-center">{{totalMEDOd20}}</td>
						    <td class="text-center">{{totalMEDOd40h}}</td>
						    <td class="text-center">{{totalMEDOr40h}}</td>
						    <td class="text-center">{{totalMEDOtues}}</td>
 						    <td class="text-center">{{totalMEDrd20}}</td>
						    <td class="text-center">{{totalMEDrd40h}}</td>
						    <td class="text-center">{{totalMEDrr40h}}</td>
						    <td class="text-center">{{totalMEDrusd}}</td>
						    						    
						    <td class="text-center">{{totalTLOd20}}</td>
						    <td class="text-center">{{totalTLOd40h}}</td>
						    <td class="text-center">{{totalTLOr40h}}</td>
						    <td class="text-center">{{totalTLOtues}}</td>
 						    <td class="text-center">{{totalTLrd20}}</td>
						    <td class="text-center">{{totalTLrd40h}}</td>
						    <td class="text-center">{{totalTLrr40h}}</td>
						    <td class="text-center">{{totalTLrusd}}</td>
						    
							</tr>

						</tbody>
					</table>
					<br> <br>

				</div>
			</div>
		</div>

</tab>
		
		
		<!-- Location Summary -I-->

<tab heading="Location Summary -I" ng-click="locSummI()" ng-if="TCFlag || CCFlag || LCFlag || ACFlag || RCFlag ">
			<div class="row "style="padding-top: 8px;">

     
      
		     <div class="col-md-3"  >
				      <div class="form-group">
				       <label class="col-md-5 control-label" style="    padding-top: 7px;">
				       		From Region </label>
				       <div class="col-md-7">
				      <selectivity list="regionlist" property="territory.region" id="region"
									ng-model="territory.region" validation="required" name="region"
									friendly-name="Region" disabled="TCFlag || LCFlag || CCFlag || ACFlag"></selectivity>
				       </div>
				      </div>
		     	</div> 
		     	
		     	
		     	
		       <div class="col-md-3"   >
				      <div class="form-group">
				       <label class="col-md-5 control-label" style="padding-top: 7px;">
        Country </label>
				        
				       <div class="col-md-7">
				     		<selectivity list="countryList" property="territory.country"
										id="country" ng-model="territory.country" 
										data-toggle="tooltip" title="Please Enter Country"
										name="country" disabled="TCFlag || LCFlag  || ACFlag">
							</selectivity>   
						</div>
				      </div>
		     	</div>  
		     	
		     	
		     	 <div class="col-md-3"  ng-if="!ACFlag" >
				     <div class="form-group">
								<label class="col-md-5 control-label">POL(Port) </label>
								
								<div class="col-md-7">
									<selectivity list="polList" property="territory.polregion" 
										id="polregion" data-ng-model="territory.polregion"
										name="polregion" validation="required"
										friendly-name="polregion"
										form-name="localForm" ></selectivity>
								</div>
				</div>
		     	</div> 
		     	
		     	
		     	 <div class="col-md-3"  ng-if="ACFlag" >
				     <div class="form-group">
								<label class="col-md-5 control-label">POL(Port) </label>
								
								<div class="col-md-7">
									<selectivity list="polList" property="territory.polregion" 
										id="polregion" data-ng-model="territory.polregion"
										name="polregion" validation="required"
										friendly-name="polregion"
										form-name="localForm" ></selectivity>
								</div>
				</div>
		     	</div> 
		     	
		     	
		     	
							   
		     	
		     	<div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;">Year </label>
       <div class="col-md-7">
       		<selectivity list="yrList" property="territory.year" id="year"
										ng-model="territory.year"  name="year"
									friendly-name="year"></selectivity>
       </div>
      </div>
     </div>
    
    
    
     
     <div class="col-md-3" style="padding-top: 2px;">
      <div class="form-group">
       <label class="col-md-5 control-label" style="padding-top: 5px;">Month </label>
       <div class="col-md-7">

  	<selectivity list="monList" property="territory.month" id="month"
	ng-model="territory.month"  name="month"
    friendly-name="month"></selectivity>
  									
  										
       </div>
      </div>
     </div>
    
     
     
     <br>     <br>
          <br>
          <br>
      <br>
      
      <div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" 
								class="btn btn-success"
								ng-click="locationSummarySearch(territory)">
								<i class="fa fa-save"></i> Search

							</button>
							
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-primary" type="button" ng-click="LocationSummaryexportExcel()">
        <span class="fa fa-file-excel-o"> </span> Export to Excel 
        <a id="LocationProfile" stype="display:none"
					href="filePath/Location_Summary_sheet.xlsx" download="Location_Summary_sheet.xlsx"></a>
       </button>
       </security:authorize>  
							
						<button class="btn btn-info" type="button"
								data-ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							
							<button class="btn btn-danger" type="button" data-ng-click="view()">
								<i class="fa fa-bars"></i> LOGIC
							</button>
							</div>
					</div>
				</div>
     
     </div>
     
     		<div class="table-responsive tableFixed" style="border: 1px solid #CCC;">
			<div class="panel-body" style="width: 170%;">
				<div class="row" id="items">
					<table class="table table-striped b-t b-light HeaderFreeze" >
						<thead>
							<tr>
								<th colspan=2 class="width_5 text-center first-col"></th>
								<th colspan=8 class="width_5 text-center">Far East</th>
								<th colspan=8 class="width_5 text-center">SOUTH EAST ASIA</th>
								<th colspan=8 class="width_5 text-center">SOUTH ASIA</th>
								<th colspan=8 class="width_5 text-center">MIDDLE  EAST</th>
								<th colspan=8 class="width_5 text-center">REDSEA</th>
								<th colspan=8 class="width_5 text-center">EAST AFRICA</th>
								<th colspan=8 class="width_5 text-center">MEDITERRANEAN</th> 
								<th colspan=8 class="width_5 text-center">TOTAL LOADING</th> 

							</tr>

							<tr>

								<th colspan=2 class="width_5 text-center first-col"></th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>

							</tr>
 
							<tr>
								<th colspan=1 class="width_5 text-center first-col">TERRITORY</th>
								<th colspan=1 class="width_5 text-center "></th>
								
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>

							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objlocation) in getLocationSummaryList">
								
								<td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="left"
												style="color: white;">{{objlocation.custcode}}</label>

										</div>
										
										
									</div> 
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">
											</label>

										</div>
									</div>
								</td>
								

								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.naod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.naod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.naor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.naotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.nard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.nard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.narr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.narusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.seaod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.seaod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.seaor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.seaotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.seard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.seard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.searr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.searusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
								
								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.saod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.saod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.saor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.saotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.sard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.sard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.sarr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.sarusd}}
											</label>

										</div>
									</div>
									
								</td>
								
				<!-- <middleEastAsia>	 -->					
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.meod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.meod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.meor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.meotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.merd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.merd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.merr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.merusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
					<!-- <RedSea>	 -->
					
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.rsod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.rsod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.rsor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.rsotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.rsrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.rsrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.rsrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.rsrusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							<!-- <EastAfrica>	 -->
<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.eaod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.eaod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.eaor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.eaotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.eard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.eard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.earr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.earusd}}
											</label>

										</div>
									</div>
									
								</td>
								
							<!-- Mediterrian -->
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.medod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.medod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.medor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.medotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.medrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.medrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.medrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.medrusd}}
											</label>

										</div>
									</div>
									
								</td>	
				<!-- totalLoading -->
				<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.totlod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.totlod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.totlor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.totlotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.totlrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.totlrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.totlrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.totlrusd}}
											</label>

										</div>
									</div>
									
								</td>
							</tr>
							
							<tr  style = " background: #1c0669;  color :white;">
							
							<!-- <td colspan="2" class="width_5 first-col">Total </td> -->
							
							<td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="left"
												style="color: white;">Total</label>

										</div>
										
										
									</div> 
									
								</td>
							<td class="text-center"></td>
							
							<td class="text-center">{{totalLocSumNAOd20}}</td>
						    <td class="text-center">{{totalLocSumNAOd40h}}</td>
						    <td class="text-center">{{totalLocSumNAOr40h}}</td>
						    <td class="text-center">{{totalLocSumNAOtues}}</td>
 						    <td class="text-center">{{totalLocSumNArd20}}</td>
						    <td class="text-center">{{totalLocSumNArd40h}}</td>
						    <td class="text-center">{{totalLocSumNArr40h}}</td>
						    <td class="text-center">{{totalLocSumNArusd}}</td>
						    
						    
						    

						    
 						   <td class="text-center">{{totalLocSumSEAOd20}}</td>
						    <td class="text-center">{{totalLocSumSEAOd40h}}</td>
						    <td class="text-center">{{totalLocSumSEAOr40h}}</td>
						    <td class="text-center">{{totalLocSumSEAOtues}}</td>
 						    <td class="text-center">{{totalLocSumSEArd20}}</td>
						    <td class="text-center">{{totalLocSumSEArd40h}}</td>
						    <td class="text-center">{{totalLocSumSEArr40h}}</td>
						    <td class="text-center">{{totalLocSumSEArusd}}</td>
						    
						    
						       <td class="text-center">{{totalLocSumSAOd20}}</td>
						    <td class="text-center">{{totalLocSumSAOd40h}}</td>
						    <td class="text-center">{{totalLocSumSAOr40h}}</td>
						    <td class="text-center">{{totalLocSumSAOtues}}</td>
 						    <td class="text-center">{{totalLocSumSArd20}}</td>
						    <td class="text-center">{{totalLocSumSArd40h}}</td>
						    <td class="text-center">{{totalLocSumSArr40h}}</td>
						    <td class="text-center">{{totalLocSumSArusd}}</td>
						    
						    
						     <td class="text-center">{{totalLocSumMEOd20}}</td>
						    <td class="text-center">{{totalLocSumMEOd40h}}</td>
						    <td class="text-center">{{totalLocSumMEOr40h}}</td>
						    <td class="text-center">{{totalLocSumMEOtues}}</td>
 						    <td class="text-center">{{totalLocSumMErd20}}</td>
						    <td class="text-center">{{totalLocSumMErd40h}}</td>
						    <td class="text-center">{{totalLocSumMErr40h}}</td>
						    <td class="text-center">{{totalLocSumMErusd}}</td>
						    
						    
						   	<td class="text-center">{{totalLocSumRSOd20}}</td>
						    <td class="text-center">{{totalLocSumRSOd40h}}</td>
						    <td class="text-center">{{totalLocSumRSOr40h}}</td>
						    <td class="text-center">{{totalLocSumRSOtues}}</td>
 						    <td class="text-center">{{totalLocSumRSrd20}}</td>
						    <td class="text-center">{{totalLocSumRSrd40h}}</td>
						    <td class="text-center">{{totalLocSumRSrr40h}}</td>
						    <td class="text-center">{{totalLocSumRSrusd}}</td>
						    
						    
                            <td class="text-center">{{totalLocSumEAOd20}}</td>
						    <td class="text-center">{{totalLocSumEAOd40h}}</td>
						    <td class="text-center">{{totalLocSumEAOr40h}}</td>
						    <td class="text-center">{{totalLocSumEAOtues}}</td>
 						    <td class="text-center">{{totalLocSumEArd20}}</td>
						    <td class="text-center">{{totalLocSumEArd40h}}</td>
						    <td class="text-center">{{totalLocSumEArr40h}}</td>
						    <td class="text-center">{{totalLocSumEArusd}}</td>
						    
						     <td class="text-center">{{totalLocSumMEDOd20}}</td>
						    <td class="text-center">{{totalLocSumMEDOd40h}}</td>
						    <td class="text-center">{{totalLocSumMEDOr40h}}</td>
						    <td class="text-center">{{totalLocSumMEDOtues}}</td>
 						    <td class="text-center">{{totalLocSumMEDrd20}}</td>
						    <td class="text-center">{{totalLocSumMEDrd40h}}</td>
						    <td class="text-center">{{totalLocSumMEDrr40h}}</td>
						    <td class="text-center">{{totalLocSumMEDrusd}}</td>
						    						    
						    <td class="text-center">{{totalLocSumTLOd20}}</td>
						    <td class="text-center">{{totalLocSumTLOd40h}}</td>
						    <td class="text-center">{{totalLocSumTLOr40h}}</td>
						    <td class="text-center">{{totalLocSumTLOtues}}</td>
 						    <td class="text-center">{{totalLocSumTLrd20}}</td>
						    <td class="text-center">{{totalLocSumTLrd40h}}</td>
						    <td class="text-center">{{totalLocSumTLrr40h}}</td>
						    <td class="text-center">{{totalLocSumTLrusd}}</td>
						    
							</tr>

						</tbody>
					</table>

					<br> <br>

				</div>
			</div>
		</div>
     
     

		</tab>	
		
		
		
		
		
		<!-- Location Summary -II-->

        <tab heading="Location Summary -II" ng-if="LCFlag || CCFlag || ACFlag || RCFlag">
			<div class="row "style="padding-top: 8px;">

     
      
		     <div class="col-md-3"  >
				      <div class="form-group">
				       <label class="col-md-5 control-label" style="    padding-top: 7px;">
				       		From Region </label>
				       <div class="col-md-7">
				      <selectivity list="regionlist" property="territory.region" id="region"
									ng-model="territory.region" validation="required" name="region"
									friendly-name="Region" disabled="CCFlag || LCFlag || ACFlag"></selectivity>
				       </div>
				      </div>
		     	</div> 
		     	
		     	
		     	
		       <div class="col-md-3"   >
				      <div class="form-group">
				       <label class="col-md-5 control-label" style="padding-top: 7px;">
        Country </label>
				        
				       <div class="col-md-7">
				     		<selectivity list="countryList" property="territory.country"
										id="country" ng-model="territory.country" 
										data-toggle="tooltip" title="Please Enter Country"
										name="country" disabled=" LCFlag || ACFlag">
							</selectivity>   
						</div>
				      </div>
		     	</div>  
		     	
		     	
		     	<!--  <div class="col-md-3"   >
				     <div class="form-group">
								<label class="col-md-5 control-label">POL </label>
								
								<div class="col-md-7">
									<selectivity list="polList" property="territory.polregion" 
										id="polregion" data-ng-model="territory.polregion"
										name="polregion" validation="required"
										friendly-name="polregion"
										form-name="localForm" ></selectivity>
								</div>
				</div>
		     	</div>  -->
		     	
		     	
		     	
							   
		     	
		     	<div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;">Year </label>
       <div class="col-md-7">
       		<selectivity list="yrList" property="territory.year" id="year"
										ng-model="territory.year"  name="year"
									friendly-name="year"></selectivity>
       </div>
      </div>
     </div>
    
    
    
     
     <div class="col-md-3" style="padding-top: 2px;">
      <div class="form-group">
       <label class="col-md-5 control-label" style="padding-top: 5px;">Month </label>
       <div class="col-md-7">

  	<selectivity list="monList" property="territory.month" id="month"
	ng-model="territory.month"  name="month"
    friendly-name="month"></selectivity>
  									
  										
       </div>
      </div>
     </div>
    
     
     
     <br>     <br>
          <br>
          <br>
      <br>
      
      <div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" 
								class="btn btn-success"
								ng-click="locationSummarySearch2(territory)">
								<i class="fa fa-save"></i> Search

							</button>
							
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-primary" type="button" ng-click="LocationSummaryexportExcel2()">
        <span class="fa fa-file-excel-o"> </span> Export to Excel 
        <a id="LocationProfile1" stype="display:none"
					href="filePath/Location_Summary2_sheet.xlsx" download="Location_Summary2_sheet.xlsx"></a>
       </button>
       </security:authorize>  
							
						<button class="btn btn-info" type="button"
								data-ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							
							<button class="btn btn-danger" type="button" data-ng-click="view()">
								<i class="fa fa-bars"></i> LOGIC
							</button>
							</div>
					</div>
				</div>
     
     </div>
     
     		<div class="table-responsive tableFixed  loctab2 " style="border: 1px solid #CCC;">
			<div class="panel-body" style="width: 170%;">
				<div class="row" id="items">
					<table class="table table-striped b-t b-light HeaderFreeze" >
						<thead>
							<tr>
								<th colspan=2 class="width_5 text-center first-col"></th>
								<th colspan=8 class="width_5 text-center">Far East</th>
								<th colspan=8 class="width_5 text-center">SOUTH EAST ASIA</th>
								<th colspan=8 class="width_5 text-center">SOUTH ASIA</th>
								<th colspan=8 class="width_5 text-center">MIDDLE  EAST</th>
								<th colspan=8 class="width_5 text-center">REDSEA</th>
								<th colspan=8 class="width_5 text-center">EAST AFRICA</th>
								<th colspan=8 class="width_5 text-center">MEDITERRANEAN</th> 
								<th colspan=8 class="width_5 text-center">TOTAL LOADING</th> 

							</tr>

							<tr>

								<th colspan=2 class="width_5 text-center first-col"></th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>

							</tr>
 
							<tr>
								<th colspan=1 class="width_5 text-center first-col">POL</th>
								<th colspan=1 class="width_5 text-center "></th>
								
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>

							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objlocation2) in getLocationSummaryList2">
								
								<td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="left"
												style="color: white;">{{objlocation2.custcode}}</label>

										</div>
										
										
									</div> 
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">
											</label>

										</div>
									</div>
								</td>
								

								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.naod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.naod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.naor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.naotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.nard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.nard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.narr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.narusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.seaod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.seaod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.seaor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.seaotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.seard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.seard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.searr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.searusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
								
								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.saod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.saod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.saor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.saotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.sard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.sard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.sarr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.sarusd}}
											</label>

										</div>
									</div>
									
								</td>
								
				<!-- <middleEastAsia>	 -->					
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.meod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.meod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.meor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.meotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.merd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.merd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.merr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.merusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
					<!-- <RedSea>	 -->
					
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.rsod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.rsod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.rsor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.rsotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.rsrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.rsrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.rsrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.rsrusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							<!-- <EastAfrica>	 -->
<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.eaod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.eaod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.eaor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.eaotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.eard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.eard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.earr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.earusd}}
											</label>

										</div>
									</div>
									
								</td>
								
							<!-- Mediterrian -->
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.medod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.medod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.medor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.medotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.medrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.medrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.medrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.medrusd}}
											</label>

										</div>
									</div>
									
								</td>	
				<!-- totalLoading -->
				<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.totlod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.totlod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.totlor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.totlotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.totlrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.totlrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.totlrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation2.totlrusd}}
											</label>

										</div>
									</div>
									
								</td>
							</tr>
							
							<tr  style = " background: #1c0669;  color :white;">
							
							<!-- <td colspan="2" class="width_5 first-col">Total </td> -->
							
							<td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="left"
												style="color: white;">Total</label>

										</div>
										
										
									</div> 
									
								</td>
							<td class="text-center"></td>
							
							<td class="text-center">{{totalLocSum2NAOd20}}</td>
						    <td class="text-center">{{totalLocSum2NAOd40h}}</td>
						    <td class="text-center">{{totalLocSum2NAOr40h}}</td>
						    <td class="text-center">{{totalLocSum2NAOtues}}</td>
 						    <td class="text-center">{{totalLocSum2NArd20}}</td>
						    <td class="text-center">{{totalLocSum2NArd40h}}</td>
						    <td class="text-center">{{totalLocSum2NArr40h}}</td>
						    <td class="text-center">{{totalLocSum2NArusd}}</td>
						    
						    
						    

						    
 						   <td class="text-center">{{totalLocSum2SEAOd20}}</td>
						    <td class="text-center">{{totalLocSum2SEAOd40h}}</td>
						    <td class="text-center">{{totalLocSum2SEAOr40h}}</td>
						    <td class="text-center">{{totalLocSum2SEAOtues}}</td>
 						    <td class="text-center">{{totalLocSum2SEArd20}}</td>
						    <td class="text-center">{{totalLocSum2SEArd40h}}</td>
						    <td class="text-center">{{totalLocSum2SEArr40h}}</td>
						    <td class="text-center">{{totalLocSum2SEArusd}}</td>
						    
						    
						       <td class="text-center">{{totalLocSum2SAOd20}}</td>
						    <td class="text-center">{{totalLocSum2SAOd40h}}</td>
						    <td class="text-center">{{totalLocSum2SAOr40h}}</td>
						    <td class="text-center">{{totalLocSum2SAOtues}}</td>
 						    <td class="text-center">{{totalLocSum2SArd20}}</td>
						    <td class="text-center">{{totalLocSum2SArd40h}}</td>
						    <td class="text-center">{{totalLocSum2SArr40h}}</td>
						    <td class="text-center">{{totalLocSum2SArusd}}</td>
						    
						    
						     <td class="text-center">{{totalLocSum2MEOd20}}</td>
						    <td class="text-center">{{totalLocSum2MEOd40h}}</td>
						    <td class="text-center">{{totalLocSum2MEOr40h}}</td>
						    <td class="text-center">{{totalLocSum2MEOtues}}</td>
 						    <td class="text-center">{{totalLocSum2MErd20}}</td>
						    <td class="text-center">{{totalLocSum2MErd40h}}</td>
						    <td class="text-center">{{totalLocSum2MErr40h}}</td>
						    <td class="text-center">{{totalLocSum2MErusd}}</td>
						    
						    
						   	<td class="text-center">{{totalLocSum2RSOd20}}</td>
						    <td class="text-center">{{totalLocSum2RSOd40h}}</td>
						    <td class="text-center">{{totalLocSum2RSOr40h}}</td>
						    <td class="text-center">{{totalLocSum2RSOtues}}</td>
 						    <td class="text-center">{{totalLocSum2RSrd20}}</td>
						    <td class="text-center">{{totalLocSum2RSrd40h}}</td>
						    <td class="text-center">{{totalLocSum2RSrr40h}}</td>
						    <td class="text-center">{{totalLocSum2RSrusd}}</td>
						    
						    
                            <td class="text-center">{{totalLocSum2EAOd20}}</td>
						    <td class="text-center">{{totalLocSum2EAOd40h}}</td>
						    <td class="text-center">{{totalLocSum2EAOr40h}}</td>
						    <td class="text-center">{{totalLocSum2EAOtues}}</td>
 						    <td class="text-center">{{totalLocSum2EArd20}}</td>
						    <td class="text-center">{{totalLocSum2EArd40h}}</td>
						    <td class="text-center">{{totalLocSum2EArr40h}}</td>
						    <td class="text-center">{{totalLocSum2EArusd}}</td>
						    
						     <td class="text-center">{{totalLocSum2MEDOd20}}</td>
						    <td class="text-center">{{totalLocSum2MEDOd40h}}</td>
						    <td class="text-center">{{totalLocSum2MEDOr40h}}</td>
						    <td class="text-center">{{totalLocSum2MEDOtues}}</td>
 						    <td class="text-center">{{totalLocSum2MEDrd20}}</td>
						    <td class="text-center">{{totalLocSum2MEDrd40h}}</td>
						    <td class="text-center">{{totalLocSum2MEDrr40h}}</td>
						    <td class="text-center">{{totalLocSum2MEDrusd}}</td>
						    						    
						    <td class="text-center">{{totalLocSum2TLOd20}}</td>
						    <td class="text-center">{{totalLocSum2TLOd40h}}</td>
						    <td class="text-center">{{totalLocSum2TLOr40h}}</td>
						    <td class="text-center">{{totalLocSum2TLOtues}}</td>
 						    <td class="text-center">{{totalLocSum2TLrd20}}</td>
						    <td class="text-center">{{totalLocSum2TLrd40h}}</td>
						    <td class="text-center">{{totalLocSum2TLrr40h}}</td>
						    <td class="text-center">{{totalLocSum2TLrusd}}</td>
						    
							</tr>

						</tbody>
					</table>

					<br> <br>

				</div>
			</div>
		</div>
     
     

		</tab>	
		
		<!-- Location Summary -II END-->
		
		<!-- Country -->
		
		
		<%-- <tab heading="Country Territory Summary " >
			<div class="row "style="padding-top: 8px;">

     
      
		       <!-- <div class="col-md-3"  >
				      <div class="form-group">
				       <label class="col-md-5 control-label" style="    padding-top: 7px;">
				       		From Region <span style="color: red;">*</span></label>
				       <div class="col-md-7">
				      <selectivity list="regionlist" property="territory.region" id="region"
									ng-model="territory.region" validation="required" name="region"
									friendly-name="Region"></selectivity>
				       </div>
				      </div>
		     	</div>  -->
		     	
		     	
		     	       <div class="col-md-3"  >
				      <div class="form-group">
				       <label class="col-md-5 control-label" style="    padding-top: 7px;">
				       		From Region ></label>
				       <div class="col-md-7">
				      <selectivity list="regionlist" property="territory.region" id="region"
									ng-model="territory.region" validation="required" name="region"
									friendly-name="Region"></selectivity>
				       </div>
				      </div>
		     	</div> 
		       <div class="col-md-3"   >
				      <div class="form-group">
				       <label class="col-md-5 control-label" style="padding-top: 7px;">
				        Country </label>
				       <div class="col-md-7">
				     		<selectivity list="countryList" property="territory.country"
										id="country" ng-model="territory.country" 
										data-toggle="tooltip" title="Please Enter Country"
										name="country">
							</selectivity>   
						</div>
				      </div>
		     	</div>     
		     	
		     	<div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;">Year</label>
       <div class="col-md-7">
       		<selectivity list="yrList" property="territory.year" id="year"
										ng-model="territory.year"  name="year"
									friendly-name="year"></selectivity>
       </div>
      </div>
     </div>
    
    
    
     
     <div class="col-md-3" style="padding-top: 2px;">
      <div class="form-group">
       <label class="col-md-5 control-label" style="padding-top: 5px;">Month</label>
       <div class="col-md-7">
       		<!-- <select  class="form-control" id="monthID" multiple="multiple" name="month"
											ng-model="territory.monthy"
											ng-options="option.text for option in monList"
											friendly-name="monthID"  ng-change="monFilt(territory)"  data-dropdownmultiselect>
  										</select> -->
  										<selectivity list="monList" property="territory.month" id="month"
										ng-model="territory.month"  name="month"
									friendly-name="month"></selectivity>
  										
  										
       </div>
      </div>
     </div>
    
     
     
     <br>     <br>
          <br>
     
     
    
          <br>
    
      <br>
      
      <div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" 
								class="btn btn-success"
								ng-click="countryTerritorysummarySearch(territory)">
								<i class="fa fa-save"></i> Search

							</button>
						
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-primary" type="button" ng-click="CountryTerritorySummaryexportExcel()">
        <span class="fa fa-file-excel-o"> </span> Export to Excel 
        <a id="CountryProfile" stype="display:none"
					href="filePath/Country_Territory_sheet.xlsx" download="Country_Territory_sheet.xlsx"></a>
       </button>
       </security:authorize> 
							
						<button class="btn btn-info" type="button"
								data-ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							</div>
					</div>
				</div>
     
     </div>
     
     				<div class="table-responsive tableFixed" style="border: 1px solid #CCC;">
			<div class="panel-body" style="width: 170%;">
				<div class="row" id="items">
					<table class="table table-striped b-t b-light HeaderFreeze">
						<thead>
							<tr>
								<th colspan=2 class="width_5 text-center first-col"></th>
								<th colspan=8 class="width_5 text-center">Far East</th>
								<th colspan=8 class="width_5 text-center">SOUTH EAST ASIA</th>
								<th colspan=8 class="width_5 text-center">SOUTH ASIA</th>
								<th colspan=8 class="width_5 text-center">MIDDLE  EAST</th>
								<th colspan=8 class="width_5 text-center">REDSEA</th>
								<th colspan=8 class="width_5 text-center">EAST AFRICA</th>
								<th colspan=8 class="width_5 text-center">MEDITERRANEAN</th>
								<th colspan=8 class="width_5 text-center">TOTAL LOADING</th> 

							</tr>

							<tr>

								<th colspan=2 class="width_5 text-center first-col"></th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>				


							</tr>
 
							<tr>
								<th colspan=1 class="width_5 text-center first-col">COUNTRY</th>
								<th colspan=1 class="width_5 text-center first-col"></th>
								
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>

							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objCountryTerritory) in getCountryTerritorySummaryList">
								
								<td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="left"
												style="color: white;">{{objCountryTerritory.custcode}}</label>

										</div>
										
										
									</div> 
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">
											</label>

										</div>
									</div>
								</td>
								

								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.naod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.naod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.naor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.naotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.nard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.nard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.narr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.narusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.seaod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.seaod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.seaor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.seaotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.seard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.seard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.searr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.searusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
								
								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.saod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.saod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.saor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.saotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.sard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.sard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.sarr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.sarusd}}
											</label>

										</div>
									</div>
									
								</td>
								
				<!-- <middleEastAsia>	 -->					
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.meod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.meod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.meor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.meotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.merd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.merd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.merr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.merusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
					<!-- <RedSea>	 -->
					
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.rsod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.rsod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.rsor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.rsotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.rsrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.rsrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.rsrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.rsrusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							<!-- <EastAfrica>	 -->
<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.eaod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.eaod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.eaor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.eaotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.eard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.eard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.earr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.earusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								<!-- Mediterrian -->
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.medod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.medod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.medor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.medotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.medrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.medrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.medrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.medrusd}}
											</label>

										</div>
									</div>
									
								</td>
								
					<!-- <---totalLoading> -->
					
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.totlod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.totlod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.totlor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.totlotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.totlrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.totlrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.totlrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryTerritory.totlrusd}}
											</label>

										</div>
									</div>
									
								</td>
							</tr>
							
							<tr  style = " background: #1c0669;  color :white;">
							
							<!-- <td colspan="2" class="width_5 first-col">Total </td> -->
							
							<td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="left"
												style="color: white;">Total</label>

										</div>
										
										
									</div> 
									
								</td>
							<td class="text-center"></td>
							
							<td class="text-center">{{totalConSumNAOd20}}</td>
						    <td class="text-center">{{totalConSumNAOd40h}}</td>
						    <td class="text-center">{{totalConSumNAOr40h}}</td>
						    <td class="text-center">{{totalConSumNAOtues}}</td>
 						    <td class="text-center">{{totalConSumNArd20}}</td>
						    <td class="text-center">{{totalConSumNArd40h}}</td>
						    <td class="text-center">{{totalConSumNArr40h}}</td>
						    <td class="text-center">{{totalConSumNArusd}}</td>
						    
						    
						    

						    
 						   <td class="text-center">{{totalConSumSEAOd20}}</td>
						    <td class="text-center">{{totalConSumSEAOd40h}}</td>
						    <td class="text-center">{{totalConSumSEAOr40h}}</td>
						    <td class="text-center">{{totalConSumSEAOtues}}</td>
 						    <td class="text-center">{{totalConSumSEArd20}}</td>
						    <td class="text-center">{{totalConSumSEArd40h}}</td>
						    <td class="text-center">{{totalConSumSEArr40h}}</td>
						    <td class="text-center">{{totalConSumSEArusd}}</td>
						    
						    
						       <td class="text-center">{{totalConSumSAOd20}}</td>
						    <td class="text-center">{{totalConSumSAOd40h}}</td>
						    <td class="text-center">{{totalConSumSAOr40h}}</td>
						    <td class="text-center">{{totalConSumSAOtues}}</td>
 						    <td class="text-center">{{totalConSumSArd20}}</td>
						    <td class="text-center">{{totalConSumSArd40h}}</td>
						    <td class="text-center">{{totalConSumSArr40h}}</td>
						    <td class="text-center">{{totalConSumSArusd}}</td>
						    
						    
						     <td class="text-center">{{totalConSumMEOd20}}</td>
						    <td class="text-center">{{totalConSumMEOd40h}}</td>
						    <td class="text-center">{{totalConSumMEOr40h}}</td>
						    <td class="text-center">{{totalConSumMEOtues}}</td>
 						    <td class="text-center">{{totalConSumMErd20}}</td>
						    <td class="text-center">{{totalConSumMErd40h}}</td>
						    <td class="text-center">{{totalConSumMErr40h}}</td>
						    <td class="text-center">{{totalConSumMErusd}}</td>
						    
						    
						   	<td class="text-center">{{totalConSumRSOd20}}</td>
						    <td class="text-center">{{totalConSumRSOd40h}}</td>
						    <td class="text-center">{{totalConSumRSOr40h}}</td>
						    <td class="text-center">{{totalConSumRSOtues}}</td>
 						    <td class="text-center">{{totalConSumRSrd20}}</td>
						    <td class="text-center">{{totalConSumRSrd40h}}</td>
						    <td class="text-center">{{totalConSumRSrr40h}}</td>
						    <td class="text-center">{{totalConSumRSrusd}}</td>
						    
						    
                            <td class="text-center">{{totalConSumEAOd20}}</td>
						    <td class="text-center">{{totalConSumEAOd40h}}</td>
						    <td class="text-center">{{totalConSumEAOr40h}}</td>
						    <td class="text-center">{{totalConSumEAOtues}}</td>
 						    <td class="text-center">{{totalConSumEArd20}}</td>
						    <td class="text-center">{{totalConSumEArd40h}}</td>
						    <td class="text-center">{{totalConSumEArr40h}}</td>
						    <td class="text-center">{{totalConSumEArusd}}</td>
						    
						     <td class="text-center">{{totalConSumMEDOd20}}</td>
						    <td class="text-center">{{totalConSumMEDOd40h}}</td>
						    <td class="text-center">{{totalConSumMEDOr40h}}</td>
						    <td class="text-center">{{totalConSumMEDOtues}}</td>
 						    <td class="text-center">{{totalConSumMEDrd20}}</td>
						    <td class="text-center">{{totalConSumMEDrd40h}}</td>
						    <td class="text-center">{{totalConSumMEDrr40h}}</td>
						    <td class="text-center">{{totalConSumMEDrusd}}</td>
						    						    
						    <td class="text-center">{{totalConSumTLOd20}}</td>
						    <td class="text-center">{{totalConSumTLOd40h}}</td>
						    <td class="text-center">{{totalConSumTLOr40h}}</td>
						    <td class="text-center">{{totalConSumTLOtues}}</td>
 						    <td class="text-center">{{totalConSumTLrd20}}</td>
						    <td class="text-center">{{totalConSumTLrd40h}}</td>
						    <td class="text-center">{{totalConSumTLrr40h}}</td>
						    <td class="text-center">{{totalConSumTLrusd}}</td>
						    
							</tr>

						</tbody>
					</table>

					<br> <br>

				</div>
			</div>
		</div>

		</tab>	
		 --%>
		<tab heading="Country To Region Summary " ng-if="CCFlag || RCFlag ">
			<div class="row "style="padding-top: 8px;">

     
     
          <div class="col-md-3"  >
				      <div class="form-group">
				       <label class="col-md-5 control-label" style="    padding-top: 7px;">
				       		From Region </label>
				       <div class="col-md-7">
				      <selectivity list="regionlist" property="territory.region" id="region"
									ng-model="territory.region" validation="required" name="region"
									friendly-name="Region" disabled="CCFlag"></selectivity>
				       </div>
				      </div>
		     	</div>
      
		       <!-- <div class="col-md-3"  >
				      <div class="form-group">
				       <label class="col-md-5 control-label" style="    padding-top: 7px;">
				       		From Region <span style="color: red;">*</span></label>
				       <div class="col-md-7">
				      <selectivity list="regionlist" property="territory.region" id="region"
									ng-model="territory.region" validation="required" name="region"
									friendly-name="Region"></selectivity>
				       </div>
				      </div>
		     	</div>  -->
		       <div class="col-md-3"   >
				      <div class="form-group">
				       <label class="col-md-5 control-label" style="padding-top: 7px;">
				        Country </label>
				       <div class="col-md-7">
				     		<selectivity list="countryList" property="territory.country"
										id="country" ng-model="territory.country" 
										data-toggle="tooltip" title="Please Enter Country"
										name="country">
							</selectivity>   
						</div>
				      </div>
		     	</div>     
		     	
		     	<div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;">Year </label>
       <div class="col-md-7">
       		<selectivity list="yrList" property="territory.year" id="year"
										ng-model="territory.year"  name="year"
									friendly-name="year"></selectivity>
       </div>
      </div>
     </div>
    
    
    
     
     <div class="col-md-3" style="padding-top: 2px;">
      <div class="form-group">
       <label class="col-md-5 control-label" style="padding-top: 5px;">Month</label>
       <div class="col-md-7">
       		<!-- <select  class="form-control" id="monthID" multiple="multiple" name="month"
											ng-model="territory.monthy"
											ng-options="option.text for option in monList"
											friendly-name="monthID"  ng-change="monFilt(territory)"  data-dropdownmultiselect>
  										</select> -->
  										<selectivity list="monList" property="territory.month" id="month"
										ng-model="territory.month"  name="month"
									friendly-name="month"></selectivity>
  										
  										
       </div>
      </div>
     </div>
    
     
     
     <br>     <br>
          <br>
     
     
    
          <br>
    
      <br>
      
      <div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" 
								class="btn btn-success"
								ng-click="countryToRegionSummarySearch(territory)">
								<i class="fa fa-save"></i> Search

							</button>
							
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-primary" type="button" ng-click="CountryToRegionSummaryexportExcel()">
        <span class="fa fa-file-excel-o"> </span> Export to Excel 
        <a id="CountryToRegionProfile" stype="display:none"
					href="filePath/Country_To_Region_sheet.xlsx" download="Country_To_Region_sheet.xlsx"></a>
       </button>
       </security:authorize> 
							
						<button class="btn btn-info" type="button"
								data-ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							
							<button class="btn btn-danger" type="button" data-ng-click="view()">
								<i class="fa fa-bars"></i> LOGIC
							</button>
							</div>
					</div>
				</div>
     
     </div>
     
     				<div class="table-responsive tableFixed" style="border: 1px solid #CCC;">
			<div class="panel-body" style="width: 170%;">
				<div class="row" id="items">
					<table class="table table-striped b-t b-light HeaderFreeze">
						<thead>
							<tr>
								<th colspan=2 class="width_5 text-center first-col"></th>
								<th colspan=8 class="width_5 text-center">Far East</th>
								<th colspan=8 class="width_5 text-center">SOUTH EAST ASIA</th>
								<th colspan=8 class="width_5 text-center">SOUTH ASIA</th>
								<th colspan=8 class="width_5 text-center">MIDDLE  EAST</th>
								<th colspan=8 class="width_5 text-center">REDSEA</th>
								<th colspan=8 class="width_5 text-center">EAST AFRICA</th>
								<th colspan=8 class="width_5 text-center">MEDITERRANEAN</th>
								<th colspan=8 class="width_5 text-center">TOTAL LOADING</th> 

							</tr>

							<tr>

								<th colspan=2 class="width_5 text-center first-col"></th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								

							</tr>
 
							<tr>
								<th colspan=1 class="width_5 text-center first-col">SUMMARY</th>
								<th colspan=1 class="width_5 text-center first-col"></th>
								
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>

							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objCountryToRegion) in getCountryToRegionSummaryList">
								
								<td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="left"
												style="color: white;">{{objCountryToRegion.custcode}}</label>

										</div>
										
										
									</div> 
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">
											</label>

										</div>
									</div>
								</td>
								

								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.naod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.naod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.naor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.naotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.nard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.nard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.narr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.narusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.seaod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.seaod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.seaor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.seaotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.seard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.seard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.searr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.searusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
								
								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.saod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.saod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.saor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.saotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.sard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.sard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.sarr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.sarusd}}
											</label>

										</div>
									</div>
									
								</td>
								
				<!-- <middleEastAsia>	 -->					
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.meod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.meod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.meor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.meotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.merd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.merd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.merr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.merusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
					<!-- <RedSea>	 -->
					
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.rsod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.rsod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.rsor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.rsotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.rsrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.rsrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.rsrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.rsrusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							<!-- <EastAfrica>	 -->
<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.eaod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.eaod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.eaor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.eaotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.eard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.eard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.earr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.earusd}}
											</label>

										</div>
									</div>
									
								</td>
								<!-- Mediterrian -->
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.medod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.medod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.medor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.medotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.medrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.medrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.medrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.medrusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
					<!-- <---Totalloading> -->
					
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.totlod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.totlod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.totlor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.totlotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.totlrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.totlrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.totlrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.totlrusd}}
											</label>

										</div>
									</div>
									
								</td>
							</tr>
							
							<tr  style = " background: #1c0669;  color :white;">
							
							<!-- <td colspan="2" class="width_5 first-col">Total </td> -->
							
							<td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="left"
												style="color: white;">Total</label>

										</div>
										
										
									</div> 
									
								</td>
							<td class="text-center"></td>
							
							<td class="text-center">{{totalContoRegSumNAOd20}}</td>
						    <td class="text-center">{{totalContoRegSumNAOd40h}}</td>
						    <td class="text-center">{{totalContoRegSumNAOr40h}}</td>
						    <td class="text-center">{{totalContoRegSumNAOtues}}</td>
 						    <td class="text-center">{{totalContoRegSumNArd20}}</td>
						    <td class="text-center">{{totalContoRegSumNArd40h}}</td>
						    <td class="text-center">{{totalContoRegSumNArr40h}}</td>
						    <td class="text-center">{{totalContoRegSumNArusd}}</td>
						    
						    
						    

						    
 						   <td class="text-center">{{totalContoRegSumSEAOd20}}</td>
						    <td class="text-center">{{totalContoRegSumSEAOd40h}}</td>
						    <td class="text-center">{{totalContoRegSumSEAOr40h}}</td>
						    <td class="text-center">{{totalContoRegSumSEAOtues}}</td>
 						    <td class="text-center">{{totalContoRegSumSEArd20}}</td>
						    <td class="text-center">{{totalContoRegSumSEArd40h}}</td>
						    <td class="text-center">{{totalContoRegSumSEArr40h}}</td>
						    <td class="text-center">{{totalContoRegSumSEArusd}}</td>
						    
						    
						       <td class="text-center">{{totalContoRegSumSAOd20}}</td>
						    <td class="text-center">{{totalContoRegSumSAOd40h}}</td>
						    <td class="text-center">{{totalContoRegSumSAOr40h}}</td>
						    <td class="text-center">{{totalContoRegSumSAOtues}}</td>
 						    <td class="text-center">{{totalContoRegSumSArd20}}</td>
						    <td class="text-center">{{totalContoRegSumSArd40h}}</td>
						    <td class="text-center">{{totalContoRegSumSArr40h}}</td>
						    <td class="text-center">{{totalContoRegSumSArusd}}</td>
						    
						    
						     <td class="text-center">{{totalContoRegSumMEOd20}}</td>
						    <td class="text-center">{{totalContoRegSumMEOd40h}}</td>
						    <td class="text-center">{{totalContoRegSumMEOr40h}}</td>
						    <td class="text-center">{{totalContoRegSumMEOtues}}</td>
 						    <td class="text-center">{{totalContoRegSumMErd20}}</td>
						    <td class="text-center">{{totalContoRegSumMErd40h}}</td>
						    <td class="text-center">{{totalContoRegSumMErr40h}}</td>
						    <td class="text-center">{{totalContoRegSumMErusd}}</td>
						    
						    
						   	<td class="text-center">{{totalContoRegSumRSOd20}}</td>
						    <td class="text-center">{{totalContoRegSumRSOd40h}}</td>
						    <td class="text-center">{{totalContoRegSumRSOr40h}}</td>
						    <td class="text-center">{{totalContoRegSumRSOtues}}</td>
 						    <td class="text-center">{{totalContoRegSumRSrd20}}</td>
						    <td class="text-center">{{totalContoRegSumRSrd40h}}</td>
						    <td class="text-center">{{totalContoRegSumRSrr40h}}</td>
						    <td class="text-center">{{totalContoRegSumRSrusd}}</td>
						    
						    
                            <td class="text-center">{{totalContoRegSumEAOd20}}</td>
						    <td class="text-center">{{totalContoRegSumEAOd40h}}</td>
						    <td class="text-center">{{totalContoRegSumEAOr40h}}</td>
						    <td class="text-center">{{totalContoRegSumEAOtues}}</td>
 						    <td class="text-center">{{totalContoRegSumEArd20}}</td>
						    <td class="text-center">{{totalContoRegSumEArd40h}}</td>
						    <td class="text-center">{{totalContoRegSumEArr40h}}</td>
						    <td class="text-center">{{totalContoRegSumEArusd}}</td>
						    
						    <td class="text-center">{{totalContoRegSumMEDOd20}}</td>
						    <td class="text-center">{{totalContoRegSumMEDOd40h}}</td>
						    <td class="text-center">{{totalContoRegSumMEDOr40h}}</td>
						    <td class="text-center">{{totalContoRegSumMEDOtues}}</td>
 						    <td class="text-center">{{totalContoRegSumMEDrd20}}</td>
						    <td class="text-center">{{totalContoRegSumMEDrd40h}}</td>
						    <td class="text-center">{{totalContoRegSumMEDrr40h}}</td>
						    <td class="text-center">{{totalContoRegSumMEDrusd}}</td>
						    						    
						    <td class="text-center">{{totalContoRegSumTLOd20}}</td>
						    <td class="text-center">{{totalContoRegSumTLOd40h}}</td>
						    <td class="text-center">{{totalContoRegSumTLOr40h}}</td>
						    <td class="text-center">{{totalContoRegSumTLOtues}}</td>
 						    <td class="text-center">{{totalContoRegSumTLrd20}}</td>
						    <td class="text-center">{{totalContoRegSumTLrd40h}}</td>
						    <td class="text-center">{{totalContoRegSumTLrr40h}}</td>
						    <td class="text-center">{{totalContoRegSumTLrusd}}</td>
						    
							</tr>

						</tbody>
					</table>

					<br> <br>

				</div>
			</div>
		</div>

		</tab>	
		
		<tab heading="Region To Region Summary" ng-if="CCFlag || RCFlag">
			<div class="row "style="padding-top: 8px;">

     
      
		        <div class="col-md-3"  >
				      <div class="form-group">
				       <label class="col-md-5 control-label" style="    padding-top: 7px;">
				       		From Region </label>
				       <div class="col-md-7">
				      <selectivity list="regionlist" property="territory.region" id="region"
									ng-model="territory.region" validation="required" name="region"
									friendly-name="Region" disabled="CCFlag"></selectivity>
				       </div>
				      </div>
		     	</div>  
		     	
		     	
		     	 
		     	
		     	<div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;">Year </label>
       <div class="col-md-7">
       		<selectivity list="yrList" property="territory.year" id="year"
										ng-model="territory.year"  name="year"
									friendly-name="year"></selectivity>
       </div>
      </div>
     </div>
    
    
    
     
     <div class="col-md-3" style="padding-top: 2px;">
      <div class="form-group">
       <label class="col-md-5 control-label" style="padding-top: 5px;">Month </label>
       <div class="col-md-7">
       		<!-- <select  class="form-control" id="monthID" multiple="multiple" name="month"
											ng-model="territory.monthy"
											ng-options="option.text for option in monList"
											friendly-name="monthID"  ng-change="monFilt(territory)"  data-dropdownmultiselect>
  										</select> -->
  										<selectivity list="monList" property="territory.month" id="month"
										ng-model="territory.month"  name="month"
									friendly-name="month"></selectivity>
  										
  										
       </div>
      </div>
     </div>
    
     
     
     <br>     <br>
          <br>
     
     
    
          <br>
    
      <br>
      
      <div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" 
								class="btn btn-success"
								ng-click="regionToregionsummarySearch()">
								<i class="fa fa-save"></i> Search

							</button>
						
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-primary" type="button" ng-click="RegionToRegionexportExcel()">
        <span class="fa fa-file-excel-o"> </span> Export to Excel 
        <a id="RegionToRegioneProfile" stype="display:none"
					href="filePath/Region_To_Regione_sheet.xlsx" download="Region_To_Regione_sheet.xlsx"></a>
       </button>
       </security:authorize> 
							
						<button class="btn btn-info" type="button"
								data-ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							
							<button class="btn btn-danger" type="button" data-ng-click="view()">
								<i class="fa fa-bars"></i> LOGIC
							</button>
							</div>
					</div>
				</div>
     
     </div>
     
     				<div class="table-responsive tableFixed" style="border: 1px solid #CCC;">
			<div class="panel-body" style="width: 170%;">
				<div class="row" id="items">
					<table class="table table-striped b-t b-light HeaderFreeze">
						<thead>
							<tr>
								<th colspan=2 class="width_5 text-center first-col"></th>
								<th colspan=8 class="width_5 text-center">Far East</th>
								<th colspan=8 class="width_5 text-center">SOUTH EAST ASIA</th>
								<th colspan=8 class="width_5 text-center">SOUTH ASIA</th>
								<th colspan=8 class="width_5 text-center">MIDDLE  EAST</th>
								<th colspan=8 class="width_5 text-center">REDSEA</th>
								<th colspan=8 class="width_5 text-center">EAST AFRICA</th>
								<th colspan=8 class="width_5 text-center">MEDITERRANEAN</th>
								<th colspan=8 class="width_5 text-center">TOTAL LOADING</th> 

							</tr>

							<tr>

								<th colspan=2 class="width_5 text-center first-col"></th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>

							</tr>
 
							<tr>
								<th colspan=1 class="width_5 text-center first-col">SUMMARY</th>
								<th colspan=1 class="width_5 text-center "></th>
								
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>

							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objRegionToRegion) in getRegionToRegionSummaryList">
								
								<td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="left"
												style="color: white;">{{objRegionToRegion.custcode}}</label>

										</div>
										
										
									</div> 
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">
											</label>

										</div>
									</div>
								</td>
								

								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.naod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.naod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.naor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.naotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.nard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.nard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.narr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.narusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.seaod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.seaod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.seaor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.seaotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.seard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.seard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.searr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.searusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
								
								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.saod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.saod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.saor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.saotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.sard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.sard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.sarr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.sarusd}}
											</label>

										</div>
									</div>
									
								</td>
								
				<!-- <middleEastAsia>	 -->					
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.meod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.meod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.meor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.meotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.merd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.merd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.merr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.merusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
					<!-- <RedSea>	 -->
					
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.rsod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.rsod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.rsor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.rsotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.rsrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.rsrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.rsrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.rsrusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							<!-- <EastAfrica>	 -->
<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.eaod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.eaod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.eaor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.eaotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.eard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.eard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.earr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.earusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								<!-- Mediterrian -->
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.medod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.medod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.medor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.medotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.medrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.medrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.medrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.medrusd}}
											</label>

										</div>
									</div>
									
								</td>
								
						<!-- <Totalloading>	 -->
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.totlod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.totlod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.totlor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.totlotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.totlrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.totlrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.totlrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objRegionToRegion.totlrusd}}
											</label>

										</div>
									</div>
									
								</td>
						
							</tr>
							
							
												<tr  style = " background: #1c0669;  color :white;">
							
							<!-- <td colspan="2" class="width_5 first-col">Total </td> -->
							
													<tr  style = " background: #1c0669;  color :white;">
							
							<!-- <td colspan="2" class="width_5 first-col">Total </td> -->
							
							<td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="left"
												style="color: white;">Total</label>

										</div>
										
										
									</div> 
									
								</td>
							<td class="text-center"></td>
							
							<td class="text-center">{{totalRegtoRegSumNAOd20}}</td>
						    <td class="text-center">{{totalRegtoRegSumNAOd40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumNAOr40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumNAOtues}}</td>
 						    <td class="text-center">{{totalRegtoRegSumNArd20}}</td>
						    <td class="text-center">{{totalRegtoRegSumNArd40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumNArr40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumNArusd}}</td>
						    
						    
						    

						    
 						   <td class="text-center">{{totalRegtoRegSumSEAOd20}}</td>
						    <td class="text-center">{{totalRegtoRegSumSEAOd40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumSEAOr40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumSEAOtues}}</td>
 						    <td class="text-center">{{totalRegtoRegSumSEArd20}}</td>
						    <td class="text-center">{{totalRegtoRegSumSEArd40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumSEArr40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumSEArusd}}</td>
						    
						    
						       <td class="text-center">{{totalRegtoRegSumSAOd20}}</td>
						    <td class="text-center">{{totalRegtoRegSumSAOd40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumSAOr40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumSAOtues}}</td>
 						    <td class="text-center">{{totalRegtoRegSumSArd20}}</td>
						    <td class="text-center">{{totalRegtoRegSumSArd40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumSArr40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumSArusd}}</td>
						    
						    
						     <td class="text-center">{{totalRegtoRegSumMEOd20}}</td>
						    <td class="text-center">{{totalRegtoRegSumMEOd40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumMEOr40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumMEOtues}}</td>
 						    <td class="text-center">{{totalRegtoRegSumMErd20}}</td>
						    <td class="text-center">{{totalRegtoRegSumMErd40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumMErr40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumMErusd}}</td>
						    
						    
						   	<td class="text-center">{{totalRegtoRegSumRSOd20}}</td>
						    <td class="text-center">{{totalRegtoRegSumRSOd40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumRSOr40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumRSOtues}}</td>
 						    <td class="text-center">{{totalRegtoRegSumRSrd20}}</td>
						    <td class="text-center">{{totalRegtoRegSumRSrd40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumRSrr40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumRSrusd}}</td>
						    
						    
                            <td class="text-center">{{totalRegtoRegSumEAOd20}}</td>
						    <td class="text-center">{{totalRegtoRegSumEAOd40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumEAOr40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumEAOtues}}</td>
 						    <td class="text-center">{{totalRegtoRegSumEArd20}}</td>
						    <td class="text-center">{{totalRegtoRegSumEArd40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumEArr40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumEArusd}}</td>
						    
						    <td class="text-center">{{totalRegtoRegSumMEDOd20}}</td>
						    <td class="text-center">{{totalRegtoRegSumMEDOd40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumMEDOr40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumMEDOtues}}</td>
 						    <td class="text-center">{{totalRegtoRegSumMEDrd20}}</td>
						    <td class="text-center">{{totalRegtoRegSumMEDrd40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumMEDrr40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumMEDrusd}}</td>
						    						    
						    <td class="text-center">{{totalRegtoRegSumTLOd20}}</td>
						    <td class="text-center">{{totalRegtoRegSumTLOd40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumTLOr40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumTLOtues}}</td>
 						    <td class="text-center">{{totalRegtoRegSumTLrd20}}</td>
						    <td class="text-center">{{totalRegtoRegSumTLrd40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumTLrr40h}}</td>
						    <td class="text-center">{{totalRegtoRegSumTLrusd}}</td>
						    
							</tr>

						</tbody>
					</table>

					<br> <br>

				</div>
			</div>
		</div>

		</tab>	
		
				
		<%-- <!-- Territory's POL to POD's START -->

<tab heading="POL to POD's Summary" >
			<div class="row "style="padding-top: 8px;">

     
      
		     <div class="col-md-3"  >
				      <div class="form-group">
				       <label class="col-md-5 control-label" style="    padding-top: 7px;">
				       		From Region </label>
				       <div class="col-md-7">
				      <selectivity list="regionlist" property="territory.region" id="region"
									ng-model="territory.region" validation="required" name="region"
									friendly-name="Region"></selectivity>
				       </div>
				      </div>
		     	</div> 
		     	
		     	
		     	
		       <div class="col-md-3"   >
				      <div class="form-group">
				       <label class="col-md-5 control-label" style="padding-top: 7px;">
        Country </label>
				        
				       <div class="col-md-7">
				     		<selectivity list="countryList" property="territory.country"
										id="country" ng-model="territory.country" 
										data-toggle="tooltip" title="Please Enter Country"
										name="country">
							</selectivity>   
						</div>
				      </div>
		     	</div>  
		     	
		     	
		     	 <div class="col-md-3"   >
				     <div class="form-group">
								<label class="col-md-5 control-label">POL <span
									style="color: red;">*</span></label>
								
								<div class="col-md-7">
									<selectivity list="polList" property="territory.polregion" 
										id="polregion" data-ng-model="territory.polregion"
										name="polregion" validation="required"
										friendly-name="polregion"
										form-name="localForm" ></selectivity>
								</div>
				</div>
		     	</div> 
		     	
		     	
		     	
							   
		     	
		     	<div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;">Year <span
									style="color: red;">*</span></label>
       <div class="col-md-7">
       		<selectivity list="yrList" property="territory.year" id="year"
										ng-model="territory.year"  name="year"
									friendly-name="year"></selectivity>
       </div>
      </div>
     </div>
    
    
    
     
     <div class="col-md-3" style="padding-top: 2px;">
      <div class="form-group">
       <label class="col-md-5 control-label" style="padding-top: 5px;">Month <span
									style="color: red;">*</span></label>
       <div class="col-md-7">

  	<selectivity list="monList" property="territory.month" id="month"
	ng-model="territory.month"  name="month"
    friendly-name="month"></selectivity>
  									
  										
       </div>
      </div>
     </div>
    
     
     
     <br>     <br>
          <br>
          <br>
      <br>
      
      <div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" 
								class="btn btn-success"
								ng-click="locationSummarySearch(territory)">
								<i class="fa fa-save"></i> Search

							</button>
							
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-primary" type="button" ng-click="exportExcelmain()">
        <span class="fa fa-file-excel-o"> </span> Export to Excel 
        <a id="customerProfile" stype="display:none"
					href="filePath/Territory_Sales_sheet.xlsx" download="Territory_Sales_sheet.xlsx"></a>
       </button>
       </security:authorize>
							
						<button class="btn btn-info" type="button"
								data-ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							</div>
					</div>
				</div>
     
     </div>
     
     		<div class="table-responsive tableFixed" style="border: 1px solid #CCC;">
			<div class="panel-body" style="width: 170%;">
				<div class="row" id="items">
					<table class="table table-striped b-t b-light HeaderFreeze">
						<thead>
							<tr>
								<th colspan=2 class="width_5 text-center first-col"></th>
								<th colspan=8 class="width_5 text-center">Far East</th>
								<th colspan=8 class="width_5 text-center">SOUTH EAST ASIA</th>
								<th colspan=8 class="width_5 text-center">SOUTH ASIA</th>
								<th colspan=8 class="width_5 text-center">MIDDLE  EAST</th>
								<th colspan=8 class="width_5 text-center">REDSEA</th>
								<th colspan=8 class="width_5 text-center">EAST AFRICA</th>
								<th colspan=8 class="width_5 text-center">TOTAL LOADING</th> 

							</tr>

							<tr>

								<th colspan=2 class="width_5 text-center first-col"></th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								


							</tr>
 
							<tr>
								<th colspan=1 class="width_5 text-center first-col">TERRITORY</th>
								<th colspan=1 class="width_5 text-center "></th>
								
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>

							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objlocation) in getLocationSummaryList">
								
								<td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="left"
												style="color: white;">{{objlocation.custcode}}</label>

										</div>
										
										
									</div> 
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">
											</label>

										</div>
									</div>
								</td>
								

								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.naod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.naod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.naor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.naotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.nard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.nard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.narr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.narusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.seaod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.seaod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.seaor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.seaotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.seard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.seard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.searr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.searusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
								
								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.saod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.saod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.saor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.saotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.sard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.sard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.sarr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.sarusd}}
											</label>

										</div>
									</div>
									
								</td>
								
				<!-- <middleEastAsia>	 -->					
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.meod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.meod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.meor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.meotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.merd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.merd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.merr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.merusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
					<!-- <RedSea>	 -->
					
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.rsod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.rsod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.rsor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.rsotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.rsrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.rsrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.rsrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.rsrusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							<!-- <EastAfrica>	 -->
<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.eaod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.eaod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.eaor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.eaotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.eard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.eard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.earr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.earusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
				<!-- totalLoading -->
				<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.totlod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.totlod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.totlor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.totlotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.totlrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.totlrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.totlrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objlocation.totlrusd}}
											</label>

										</div>
									</div>
									
								</td>
							</tr>
							
							<tr  style = " background: #1c0669;  color :white;">
							
							<!-- <td colspan="2" class="width_5 first-col">Total </td> -->
							
							<td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="left"
												style="color: white;">Total</label>

										</div>
										
										
									</div> 
									
								</td>
							<td class="text-center"></td>
							
							<td class="text-center">{{totalLocSumNAOd20}}</td>
						    <td class="text-center">{{totalLocSumNAOd40h}}</td>
						    <td class="text-center">{{totalLocSumNAOr40h}}</td>
						    <td class="text-center">{{totalLocSumNAOtues}}</td>
 						    <td class="text-center">{{totalLocSumNArd20}}</td>
						    <td class="text-center">{{totalLocSumNArd40h}}</td>
						    <td class="text-center">{{totalLocSumNArr40h}}</td>
						    <td class="text-center">{{totalLocSumNArusd}}</td>
						    
						    
						    

						    
 						   <td class="text-center">{{totalLocSumSEAOd20}}</td>
						    <td class="text-center">{{totalLocSumSEAOd40h}}</td>
						    <td class="text-center">{{totalLocSumSEAOr40h}}</td>
						    <td class="text-center">{{totalLocSumSEAOtues}}</td>
 						    <td class="text-center">{{totalLocSumSEArd20}}</td>
						    <td class="text-center">{{totalLocSumSEArd40h}}</td>
						    <td class="text-center">{{totalLocSumSEArr40h}}</td>
						    <td class="text-center">{{totalLocSumSEArusd}}</td>
						    
						    
						       <td class="text-center">{{totalLocSumSAOd20}}</td>
						    <td class="text-center">{{totalLocSumSAOd40h}}</td>
						    <td class="text-center">{{totalLocSumSAOr40h}}</td>
						    <td class="text-center">{{totalLocSumSAOtues}}</td>
 						    <td class="text-center">{{totalLocSumSArd20}}</td>
						    <td class="text-center">{{totalLocSumSArd40h}}</td>
						    <td class="text-center">{{totalLocSumSArr40h}}</td>
						    <td class="text-center">{{totalLocSumSArusd}}</td>
						    
						    
						     <td class="text-center">{{totalLocSumMEOd20}}</td>
						    <td class="text-center">{{totalLocSumMEOd40h}}</td>
						    <td class="text-center">{{totalLocSumMEOr40h}}</td>
						    <td class="text-center">{{totalLocSumMEOtues}}</td>
 						    <td class="text-center">{{totalLocSumMErd20}}</td>
						    <td class="text-center">{{totalLocSumMErd40h}}</td>
						    <td class="text-center">{{totalLocSumMErr40h}}</td>
						    <td class="text-center">{{totalLocSumMErusd}}</td>
						    
						    
						   	<td class="text-center">{{totalLocSumRSOd20}}</td>
						    <td class="text-center">{{totalLocSumRSOd40h}}</td>
						    <td class="text-center">{{totalLocSumRSOr40h}}</td>
						    <td class="text-center">{{totalLocSumRSOtues}}</td>
 						    <td class="text-center">{{totalLocSumRSrd20}}</td>
						    <td class="text-center">{{totalLocSumRSrd40h}}</td>
						    <td class="text-center">{{totalLocSumRSrr40h}}</td>
						    <td class="text-center">{{totalLocSumRSrusd}}</td>
						    
						    
                            <td class="text-center">{{totalLocSumEAOd20}}</td>
						    <td class="text-center">{{totalLocSumEAOd40h}}</td>
						    <td class="text-center">{{totalLocSumEAOr40h}}</td>
						    <td class="text-center">{{totalLocSumEAOtues}}</td>
 						    <td class="text-center">{{totalLocSumEArd20}}</td>
						    <td class="text-center">{{totalLocSumEArd40h}}</td>
						    <td class="text-center">{{totalLocSumEArr40h}}</td>
						    <td class="text-center">{{totalLocSumEArusd}}</td>
						    						    
						    <td class="text-center">{{totalLocSumTLOd20}}</td>
						    <td class="text-center">{{totalLocSumTLOd40h}}</td>
						    <td class="text-center">{{totalLocSumTLOr40h}}</td>
						    <td class="text-center">{{totalLocSumTLOtues}}</td>
 						    <td class="text-center">{{totalLocSumTLrd20}}</td>
						    <td class="text-center">{{totalLocSumTLrd40h}}</td>
						    <td class="text-center">{{totalLocSumTLrr40h}}</td>
						    <td class="text-center">{{totalLocSumTLrusd}}</td>
						    
							</tr>

						</tbody>
					</table>

					<br> <br>

				</div>
			</div>
		</div>
     
     

		</tab>	
		<!-- Territory's POL to POD's END -->
		
		
		<!-- Territory POL to Region wise START-->
<tab heading="POL to Region wise Summary " >
			<div class="row "style="padding-top: 8px;">

     
     
          <div class="col-md-3"  >
				      <div class="form-group">
				       <label class="col-md-5 control-label" style="    padding-top: 7px;">
				       		From Region </label>
				       <div class="col-md-7">
				      <selectivity list="regionlist" property="territory.region" id="region"
									ng-model="territory.region" validation="required" name="region"
									friendly-name="Region"></selectivity>
				       </div>
				      </div>
		     	</div>
      
		       <!-- <div class="col-md-3"  >
				      <div class="form-group">
				       <label class="col-md-5 control-label" style="    padding-top: 7px;">
				       		From Region <span style="color: red;">*</span></label>
				       <div class="col-md-7">
				      <selectivity list="regionlist" property="territory.region" id="region"
									ng-model="territory.region" validation="required" name="region"
									friendly-name="Region"></selectivity>
				       </div>
				      </div>
		     	</div>  -->
		       <div class="col-md-3"   >
				      <div class="form-group">
				       <label class="col-md-5 control-label" style="padding-top: 7px;">
				        Country </label>
				       <div class="col-md-7">
				     		<selectivity list="getcountryList" property="territory.country"
										id="country" ng-model="territory.country" 
										data-toggle="tooltip" title="Please Enter Country"
										name="country">
							</selectivity>   
						</div>
				      </div>
		     	</div>     
		     	
		     	<div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;">Year </label>
       <div class="col-md-7">
       		<selectivity list="yrList" property="territory.year" id="year"
										ng-model="territory.year"  name="year"
									friendly-name="year"></selectivity>
       </div>
      </div>
     </div>
    
    
    
     
     <div class="col-md-3" style="padding-top: 2px;">
      <div class="form-group">
       <label class="col-md-5 control-label" style="padding-top: 5px;">Month</label>
       <div class="col-md-7">
       		<!-- <select  class="form-control" id="monthID" multiple="multiple" name="month"
											ng-model="territory.monthy"
											ng-options="option.text for option in monList"
											friendly-name="monthID"  ng-change="monFilt(territory)"  data-dropdownmultiselect>
  										</select> -->
  										<selectivity list="monList" property="territory.month" id="month"
										ng-model="territory.month"  name="month"
									friendly-name="month"></selectivity>
  										
  										
       </div>
      </div>
     </div>
    
     
     
     <br>     <br>
          <br>
     
     
    
          <br>
    
      <br>
      
      <div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" 
								class="btn btn-success"
								ng-click="countryToRegionSummarySearch(territory)">
								<i class="fa fa-save"></i> Search

							</button>
							
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-primary" type="button" ng-click="exportExcelmain()">
        <span class="fa fa-file-excel-o"> </span> Export to Excel 
        <a id="customerProfile" stype="display:none"
					href="filePath/Territory_Sales_sheet.xlsx" download="Territory_Sales_sheet.xlsx"></a>
       </button>
       </security:authorize>
							
						<button class="btn btn-info" type="button"
								data-ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							</div>
					</div>
				</div>
     
     </div>
     
     				<div class="table-responsive tableFixed" style="border: 1px solid #CCC;">
			<div class="panel-body" style="width: 170%;">
				<div class="row" id="items">
					<table class="table table-striped b-t b-light HeaderFreeze">
						<thead>
							<tr>
								<th colspan=2 class="width_5 text-center first-col"></th>
								<th colspan=8 class="width_5 text-center">Far East</th>
								<th colspan=8 class="width_5 text-center">SOUTH EAST ASIA</th>
								<th colspan=8 class="width_5 text-center">SOUTH ASIA</th>
								<th colspan=8 class="width_5 text-center">MIDDLE  EAST</th>
								<th colspan=8 class="width_5 text-center">REDSEA</th>
								<th colspan=8 class="width_5 text-center">EAST AFRICA</th>
								<th colspan=8 class="width_5 text-center">TOTAL LOADING</th> 

							</tr>

							<tr>

								<th colspan=2 class="width_5 text-center first-col"></th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								
								<th colspan=4 class="width_5 text-center">OUTLOOK</th>
								<th colspan=4 class="width_5 text-center">REVENUE(USD)</th>
								


							</tr>
 
							<tr>
								<th colspan=1 class="width_5 text-center first-col">SUMMARY</th>
								<th colspan=1 class="width_5 text-center first-col"></th>
								
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>
								
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">TUES</th>
								<th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center">USD</th>

							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objCountryToRegion) in getCountryToRegionSummaryList">
								
								<td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="left"
												style="color: white;">{{objCountryToRegion.custcode}}</label>

										</div>
										
										
									</div> 
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">
											</label>

										</div>
									</div>
								</td>
								

								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.naod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.naod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.naor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.naotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.nard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.nard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.narr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.narusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.seaod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.seaod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.seaor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.seaotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.seard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.seard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.searr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.searusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
								
								
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.saod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.saod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.saor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.saotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.sard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.sard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.sarr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.sarusd}}
											</label>

										</div>
									</div>
									
								</td>
								
				<!-- <middleEastAsia>	 -->					
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.meod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.meod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.meor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.meotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.merd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.merd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.merr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.merusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
					<!-- <RedSea>	 -->
					
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.rsod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.rsod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.rsor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.rsotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.rsrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.rsrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.rsrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.rsrusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							<!-- <EastAfrica>	 -->
<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.eaod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.eaod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.eaor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.eaotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.eard20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.eard40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.earr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.earusd}}
											</label>

										</div>
									</div>
									
								</td>
								
								
								
					<!-- <---Totalloading> -->
					
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.totlod20}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.totlod40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.totlor40h}}
											</label>

										</div>
									</div>
									
								</td>
								
								<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.totlotues}}
											</label>

										</div>
									</div>
									
								</td>
								
								
							
								
						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.totlrd20}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.totlrd40h}}
											</label>

										</div>
									</div>
									
								</td>
								
					<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.totlrr40h}}
											</label>

										</div>
									</div>
									
								</td>

						<td class="width_5">
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="center">{{objCountryToRegion.totlrusd}}
											</label>

										</div>
									</div>
									
								</td>
							</tr>
							
							<tr  style = " background: #1c0669;  color :white;">
							
							<!-- <td colspan="2" class="width_5 first-col">Total </td> -->
							
							<td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
									<div class="row">
										<div class="col-xs-12">
											<label class="control-label" align="left"
												style="color: white;">Total</label>

										</div>
										
										
									</div> 
									
								</td>
							<td class="text-center"></td>
							
							<td class="text-center">{{totalContoRegSumNAOd20}}</td>
						    <td class="text-center">{{totalContoRegSumNAOd40h}}</td>
						    <td class="text-center">{{totalContoRegSumNAOr40h}}</td>
						    <td class="text-center">{{totalContoRegSumNAOtues}}</td>
 						    <td class="text-center">{{totalContoRegSumNArd20}}</td>
						    <td class="text-center">{{totalContoRegSumNArd40h}}</td>
						    <td class="text-center">{{totalContoRegSumNArr40h}}</td>
						    <td class="text-center">{{totalContoRegSumNArusd}}</td>
						    
						    
						    

						    
 						   <td class="text-center">{{totalContoRegSumSEAOd20}}</td>
						    <td class="text-center">{{totalContoRegSumSEAOd40h}}</td>
						    <td class="text-center">{{totalContoRegSumSEAOr40h}}</td>
						    <td class="text-center">{{totalContoRegSumSEAOtues}}</td>
 						    <td class="text-center">{{totalContoRegSumSEArd20}}</td>
						    <td class="text-center">{{totalContoRegSumSEArd40h}}</td>
						    <td class="text-center">{{totalContoRegSumSEArr40h}}</td>
						    <td class="text-center">{{totalContoRegSumSEArusd}}</td>
						    
						    
						       <td class="text-center">{{totalContoRegSumSAOd20}}</td>
						    <td class="text-center">{{totalContoRegSumSAOd40h}}</td>
						    <td class="text-center">{{totalContoRegSumSAOr40h}}</td>
						    <td class="text-center">{{totalContoRegSumSAOtues}}</td>
 						    <td class="text-center">{{totalContoRegSumSArd20}}</td>
						    <td class="text-center">{{totalContoRegSumSArd40h}}</td>
						    <td class="text-center">{{totalContoRegSumSArr40h}}</td>
						    <td class="text-center">{{totalContoRegSumSArusd}}</td>
						    
						    
						     <td class="text-center">{{totalContoRegSumMEOd20}}</td>
						    <td class="text-center">{{totalContoRegSumMEOd40h}}</td>
						    <td class="text-center">{{totalContoRegSumMEOr40h}}</td>
						    <td class="text-center">{{totalContoRegSumMEOtues}}</td>
 						    <td class="text-center">{{totalContoRegSumMErd20}}</td>
						    <td class="text-center">{{totalContoRegSumMErd40h}}</td>
						    <td class="text-center">{{totalContoRegSumMErr40h}}</td>
						    <td class="text-center">{{totalContoRegSumMErusd}}</td>
						    
						    
						   	<td class="text-center">{{totalContoRegSumRSOd20}}</td>
						    <td class="text-center">{{totalContoRegSumRSOd40h}}</td>
						    <td class="text-center">{{totalContoRegSumRSOr40h}}</td>
						    <td class="text-center">{{totalContoRegSumRSOtues}}</td>
 						    <td class="text-center">{{totalContoRegSumRSrd20}}</td>
						    <td class="text-center">{{totalContoRegSumRSrd40h}}</td>
						    <td class="text-center">{{totalContoRegSumRSrr40h}}</td>
						    <td class="text-center">{{totalContoRegSumRSrusd}}</td>
						    
						    
                            <td class="text-center">{{totalContoRegSumEAOd20}}</td>
						    <td class="text-center">{{totalContoRegSumEAOd40h}}</td>
						    <td class="text-center">{{totalContoRegSumEAOr40h}}</td>
						    <td class="text-center">{{totalContoRegSumEAOtues}}</td>
 						    <td class="text-center">{{totalContoRegSumEArd20}}</td>
						    <td class="text-center">{{totalContoRegSumEArd40h}}</td>
						    <td class="text-center">{{totalContoRegSumEArr40h}}</td>
						    <td class="text-center">{{totalContoRegSumEArusd}}</td>
						    						    
						    <td class="text-center">{{totalContoRegSumTLOd20}}</td>
						    <td class="text-center">{{totalContoRegSumTLOd40h}}</td>
						    <td class="text-center">{{totalContoRegSumTLOr40h}}</td>
						    <td class="text-center">{{totalContoRegSumTLOtues}}</td>
 						    <td class="text-center">{{totalContoRegSumTLrd20}}</td>
						    <td class="text-center">{{totalContoRegSumTLrd40h}}</td>
						    <td class="text-center">{{totalContoRegSumTLrr40h}}</td>
						    <td class="text-center">{{totalContoRegSumTLrusd}}</td>
						    
							</tr>

						</tbody>
					</table>

					<br> <br>

				</div>
			</div>
		</div>

		</tab>	 --%>
		<!--Territory POL to Region wise END -->
		
		</tabset>
		<!-- end widget content -->
	</div>
</div>

<script type="text/ng-template" id="approvePopup"> 

<style type="text/css">
.textareath {
	resize: vertical;
	max-height: 100px;
}

.ngdialog-content {
	width: 50% !important;
	bottom: 40px !important;
	margin: 2 auto !important;
}
</style>
<div class="wrapper-md">
	<div class="row">
	<div class="panel panel-default panel-default-form">
	<div class="col-sm-12" >
	<span><b>
		<!--  RATES UPLOAD LOG -->
	</b></span>
	</div>
	</div>
	<div class="panel-body">
	  <form class="form-horizontal" method="POST" name="ratequotationForm" novalidate>
		<div class="row">
          
           <br>

		  <div class="col-sm-12 col-md-12 col-lg-12">
			<fieldset>

               <div style="margin-left: 3%;">
                 <div class="form-group" style=" padding-left: 5%;font-size: 129%;color: #fff;padding-right:6px;
                     background-image: linear-gradient(120deg, #277a0e 0%, #9ce1a5 83%); padding-block: 1%;">
				     REQUESTED DETAILS
				 </div>
              </div>

               <div>
                 <div class="form-group">
				   <div class="col-md-9" style="margin-left: 10%;">
                       <textarea type="text" class="form-control input-sm" name="address" form-name="ratequotationForm"
					    class="custom-scroll width_250 resize-none" rows="3" ng-model="territory.requestDetails" disabled
                        style="font-size: 129%;font-weight: bold;"></textarea>
                     </div>
				</div>
               </div>

			</fieldset>
		 </div>

          

			<div class="form-actions" style="margin-top: 16%;width: 98%;margin-left: 1%;">
				<div class="row">
					<div class="col-md-12">

                        <button class="btn btn-success" type="reset"
							class="btn btn-success" ng-click="approvedata(territory)">
							<i class="fa fa-success"></i> Yes
						</button>

                        <button class="btn btn-danger" type="reset"
							class="btn btn-success" ng-click="cancelpopup()">
							<i class="fa fa-close"></i> No
						</button>
					</div>
				</div>
			</div>
		</form>
</div>
	</div>
</div>

 </script> 

 
 <script type="text/ng-template" id="requestPopup"> 

<style type="text/css">
.textareath {
	resize: vertical;
	max-height: 100px;
}

.ngdialog-content {
	width: 50% !important;
	bottom: 40px !important;
	margin: 2 auto !important;
}
</style>
<div class="wrapper-md">
	<div class="row">
	<div class="panel panel-default panel-default-form">
	<div class="col-sm-12" >
	<span><b>
		<!--  RATES UPLOAD LOG -->
	</b></span>
	</div>
	</div>
	<div class="panel-body">
	  <form class="form-horizontal" method="POST" name="ratequotationForm" novalidate>
		<div class="row">
          
           <br>

		  <div class="col-sm-12 col-md-12 col-lg-12">
			<fieldset>

               <div style="margin-left: 3%;">
                 <div class="form-group" style=" padding-left: 5%;font-size: 129%;color: #fff;padding-right:6px;
                     background-image: linear-gradient(120deg, #277a0e 0%, #9ce1a5 83%); padding-block: 1%;">
				     REQUESTED DETAILS
				 </div>
              </div>

               <div>
                 <div class="form-group">
				   <div class="col-md-9" style="margin-left: 10%;">
                       <textarea type="text" class="form-control input-sm" name="address" form-name="ratequotationForm"
					    class="custom-scroll width_250 resize-none" rows="3" ng-model="territory.requestDetails" disabled
                         style="font-size: 129%;font-weight: bold;"></textarea>
                     </div>
				</div>
               </div>

			</fieldset>
		 </div>

          

			<div class="form-actions" style="margin-top: 16%;width: 98%;margin-left: 1%;">
				<div class="row">
					<div class="col-md-12">

                        <button class="btn btn-danger" type="reset"
							class="btn btn-success" ng-click="cancelpopup()">
							<i class="fa fa-close"></i> No
						</button>
					</div>
				</div>
			</div>
		</form>
</div>
	</div>
</div>

 </script> 