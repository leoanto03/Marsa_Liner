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
}
.tableFixHeadDtl{
table-layout: fixed;
	overflow-y: scroll;
 	height: 659px;
	width: auto;
 }


</style>
	
<div class="breadcrumb-wrapper ng-scope">
<input type="hidden" value="${form_code}" id="form_code_id">
	<!-- <div class="panel-heading panel-heading-form font-bold"> -->
	<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		
		<tabset> 
		
	<!--Territory Allocation List Start -->
		
		 <tab heading="Territory Allocation List" >
		 <div class="panel panel-default panel-default-list"st-persist="territoryTable"
		      st-table="displayedCollection" st-safe-src="rowCollection">
		
            <div class="panel-body padding-10">
			  <div class="table-responsive" style=" border: 1px solid #CCC;">
				 <table class="table table-striped b-t b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head" style="background-color: #e2e2e2;">
					   <tr>
						 <th class="sorting width_10" st-sort="territoryCode">Territory Allocation Code</th>
 						 <th class="sorting width_10" st-sort="territoryPerson">Region</th>
 						 <th class="sorting width_10" st-sort="territoryHead">POL</th>
 						 <th class="sorting width_10" st-sort="territoryHead">POD</th> 
 						 <th class="sorting width_10" st-sort="territoryHead">Year</th>
 						 <th class="sorting width_10" st-sort="territoryHead">Month</th>
 						 <th class="width_5 text-center table-heading">Action</th>
					 </tr>
					</thead>
					
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" data-ng-repeat="territory in displayedCollection">
							
							<td class="sorting">{{territory.taCode}}</td>
							<td class="sorting" style="text-align:center;">{{territory.region}}</td>
							<td class="sorting">{{territory.polregion}}</td>
							<td class="sorting">{{territory.podregion}}</td>
							<td class="sorting">{{territory.year}}</td>
							<td class="sorting">{{territory.month}}</td>
							<td class=" td-actions text-center">
							  
								 <span><i class="fa  fa-pencil text-success text" data-toggle="tooltip" 
								   title="Edit"data-ng-click="edit(territory.taCode)"></i> </span>
							 
								
							
								<span><i class="fa fa-trash-o text-danger-dker text" data-toggle="tooltip" 
								 title="Delete" data-ng-click="delete(territory.taCode)"></i> </span>
							
								
						
							   <span><i class="fa fa-file-text" data-toggle="tooltip" title="View Variance Report"
								 data-ng-click="view(territory.taCode)" style="color: #00afff;"></i></span>
							</td>
						</tr>
						
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list" style="padding:0px;">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
		</div>

		</tab>
		
		
		<!--Territory Allocation Pod Wise  -->
		
		<tab heading="Allocation Comparison" ng-click="allocComparison()"  ng-if="CCFlag || LCFlag || ACFlag  || RCFlag ">
		
		   <div class="row "style="padding-top: 8px;">

                <div class="col-md-3"  >
                  <div class="form-group">
                    <label class="col-md-5 control-label" style="padding-top: 7px;">Region</label>
                      <div class="col-md-7">
                        <selectivity list="regionlist" property="territory.region" id="region"
						  ng-model="territory.region" name="region" 
						  friendly-name="Region" disabled="TCFlag || LCFlag || CCFlag || ACFlag"></selectivity>
                      </div>
                   </div>
                </div> 
     
                <div class="col-md-3">
                  <div class="form-group">
                     <label class="col-md-5 control-label" style="padding-top: 7px;">Country</label>
                       <div class="col-md-7">
                         <selectivity list="countryList" property="territory.country"
							id="country" ng-model="territory.country" data-toggle="tooltip" 
							title="Please Enter Country" 
							name="country" friendly-name="Country" disabled="TCFlag || LCFlag  || ACFlag"></selectivity>  
                       </div>
                   </div>
                </div> 
                
  		        <div class="col-md-3" ng-if="!ACFlag">
                  <div class="form-group">
                    <label class="col-md-5 control-label" style="padding-top: 7px;">POL(Port)<span style="color: red;">*</span> </label>
                      <div class="col-md-7">
       		            <selectivity list="polList" property="territory.polregion" 
						 id="polregion" data-ng-model="territory.polregion"  validation="required"
						 name="polregion" friendly-name="polregion"form-name="localForm"  ></selectivity>
                     </div>
                  </div>
               </div>
               
               <div class="col-md-3" ng-if="ACFlag">
                  <div class="form-group">
                    <label class="col-md-5 control-label" style="padding-top: 7px;">POL(Port)<span style="color: red;">*</span> </label>
                      <div class="col-md-7">
       		            <selectivity list="polList" property="territory.polregion" 
						 id="polregion" data-ng-model="territory.polregion"  validation="required"
						 name="polregion" friendly-name="polregion"form-name="localForm"  ></selectivity>
                     </div>
                  </div>
               </div>
     
     
     
               <div class="col-md-3">
                 <div class="form-group">
                   <label class="col-md-5 control-label" style="padding-top: 7px;">Territory Code </label>
                    <div class="col-md-7">
       		          <selectivity list="territoryList" property="territory.territorycode" id="territorycode"
					   ng-model="territory.territorycode"  name="territorycode"
					   friendly-name="territoryCode" ></selectivity>
                    </div>
                 </div>
              </div>
    
               <div class="col-md-3" style="padding-top: 2px;">
                 <div class="form-group">
                   <label class="col-md-5 control-label" style="padding-top: 7px;">Year</label>
                    <div class="col-md-7"  style="    padding-top: 2%;">
       		          <selectivity list="yearList" property="territory.year" id="year"
						ng-model="territory.year"  name="year" 
						friendly-name="year"></selectivity>
                   </div>
                </div>
             </div>
    
             <div class="col-md-3" style="padding-top: 3px;">
               <div class="form-group">
                 <label class="col-md-5 control-label" style="padding-top: 7px;">Month</label>
                   <div class="col-md-7" style="    padding-top: 2%;">
       		         <selectivity list="monthList" property="territory.month" id="month"
						ng-model="territory.month"  name="month"  
						friendly-name="month"></selectivity>
  		           </div>
               </div>
            </div>
        <br><br>
        <br><br>
        <br>
      
             <div class="form-actions">
			   <div class="row">
				 <div class="col-md-12">
					<button class="btn btn-success" type="button" class="btn btn-success"
					  ng-click="territorySearch(territory)">
					  <i class="fa fa-save"></i> Search
                   </button>
						
					<security:authorize access="hasRole('${form_code}_${export}')">
					   <button class="btn btn-primary" type="button" ng-click="territorySearchExcel()">
                         <span class="fa fa-file-excel-o"> </span> Export to Excel 
                          <a id="Territory_Comparison" stype="display:none" href="filePath/Territory_Comparison.xlsx" 
                          download="Territory_Comparison.xlsx"></a></button>
                    </security:authorize> 
							
					<button class="btn btn-info" type="button" data-ng-click="reset()">
					   <i class="fa fa-undo"></i> Reset
					</button>
					
					<button class="btn btn-danger" type="button" data-ng-click="viewLogicPopup()">
								<i class="fa fa-bars"></i> LOGIC
							</button>
				</div>
			</div>
		</div>
     
     </div>
		
	  <div class="panel panel-default panel-default-list"st-persist="territoryTable" st-table="displayedCollection1" 
	    st-safe-src="terrAllocationReport">
		<div class="panel-body padding-10">
			<div class="table-responsive" style=" border: 1px solid #CCC;">
				<table class="table table-striped b-t b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head" style="background-color: #e2e2e2;">
						    <tr>
						      <th colspan=1 class="width_18 text-center first-col"></th>
						      <th colspan=1 class="width_18 text-center first-col"></th>
							  <th colspan=4 class="width_5 text-center">LINER OUTLOOK</th>
							  <th colspan=4 class="width_5 text-center">SALES ALLOCATION</th>
							  <th colspan=4 class="width_5 text-center">SALES OUTLOOK</th> 
							</tr>
						  
						  <tr>
							<th colspan=1 class="width_5 text-center first-col">POL</th>
							<th colspan=1 class="width_5 text-center first-col">POD</th>	
								
							<th colspan=1 class="width_5 text-center">D20</th>
							<th colspan=1 class="width_5 text-center">D40H</th>
							<th colspan=1 class="width_5 text-center">R40H</th>
							<th colspan=1 class="width_5 text-center first-col">TEUS</th>
								
							<th colspan=1 class="width_5 text-center">D20</th>
							<th colspan=1 class="width_5 text-center">D40H</th>
							<th colspan=1 class="width_5 text-center">R40H</th>
							<th colspan=1 class="width_5 text-center first-col">TEUS</th>
								
							<th colspan=1 class="width_5 text-center">D20</th>
							<th colspan=1 class="width_5 text-center">D40H</th>
							<th colspan=1 class="width_5 text-center">R40H</th>
							<th colspan=1 class="width_5 text-center first-col">TEUS</th>
						 </tr>
							
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" data-ng-repeat="territory in displayedCollection1">
							
							<td class="sorting" style="text-align:center;">{{territory.polcode}}</td>
							<td class="sorting" style="text-align:center;">{{territory.podcode}}</td>
						
							
							
							<td class="sorting" style="text-align:center;background-color: #dbf7ff;">{{territory.dry20outlook}}</td>
							<td class="sorting" style="text-align:center;background-color: #dbf7ff;">{{territory.dry40outlook}}</td>
							<td class="sorting" style="text-align:center;background-color: #dbf7ff;">{{territory.reeferoutlook}}</td>
							<td class="sorting" style="text-align:center;background-color: #dbf7ff;">{{territory.teusoutlook}}</td>
							
							
							<td class="sorting" style="text-align:center;background-color: antiquewhite;">{{territory.d20teus}}</td>
							<td class="sorting" style="text-align:center;background-color: antiquewhite;">{{territory.d40teus}}</td>
							<td class="sorting" style="text-align:center;background-color: antiquewhite;">{{territory.r40teus}}</td>
							<td class="sorting" style="text-align:center;background-color: antiquewhite;">{{territory.totalTeus}}</td>
							
							<td class="sorting" style="text-align:center;background-color: lavender;">{{territory.actd20}}</td>
							<td class="sorting" style="text-align:center;background-color: lavender;">{{territory.actd40h}}</td>
							<td class="sorting" style="text-align:center;background-color: lavender;">{{territory.actr40h}}</td>
							<td class="sorting" style="text-align:center;background-color: lavender;">{{territory.actteus}}</td>
						</tr>
						
						
						<tr  style = " background: #1c0669;  color :white;">
							
							
							 <td  colspan=2 class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
								<div class="row" style="text-align: center;">
								  <div class="col-xs-12">
									<label class="control-label" align="center"style="color: white;">Total</label></div>
								</div> 
							</td>
							
							
 						    
						    
 						    <td class="text-center">{{totald20teusOut}}</td>
						    <td class="text-center">{{totald40teusOut}}</td>
						    <td class="text-center">{{totalr40teusOut}}</td>
						    <td class="text-center">{{totalteusAmtOut}}</td>
						    
						    <td class="text-center">{{totald20teusAcl}}</td>
						    <td class="text-center">{{totald40teusAcl}}</td>
						    <td class="text-center">{{totalr40teusAcl}}</td>
						    <td class="text-center">{{totalteusAmtAcl}}</td>
						    
 						    <td class="text-center">{{totald20teusAct}}</td>
						    <td class="text-center">{{totald40teusAct}}</td>
						    <td class="text-center">{{totalr40teusAct}}</td>
						    <td class="text-center">{{totalteusAmtAct}}</td>
						  </tr>
						    
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list" style="padding:0px;">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
		</div>
	</tab>
	
	
	
	<!--Territory Wise Comparison-->
		
		<tab heading="Territory Wise Comparison" ng-click="terrwiseAlloc()"  ng-if="CCFlag || LCFlag || ACFlag  || RCFlag">
		
		   <div class="row "style="padding-top: 8px;">

                <div class="col-md-3"  >
                  <div class="form-group">
                    <label class="col-md-5 control-label" style="padding-top: 7px;">Region</label>
                      <div class="col-md-7">
                        <selectivity list="regionlist" property="territory.region" id="region"
						  ng-model="territory.region" name="region" 
						  friendly-name="Region"  disabled="TCFlag || LCFlag || CCFlag || ACFlag"></selectivity>
                      </div>
                   </div>
                </div> 
     
                <div class="col-md-3">
                  <div class="form-group">
                     <label class="col-md-5 control-label" style="padding-top: 7px;">Country</label>
                       <div class="col-md-7">
                         <selectivity list="countryList" property="territory.country"
							id="country" ng-model="territory.country" data-toggle="tooltip" 
							title="Please Enter Country" 
							name="country" friendly-name="Country" disabled="TCFlag || LCFlag || ACFlag"></selectivity>  
                       </div>
                   </div>
                </div> 
                
  		        <div class="col-md-3" ng-if="!ACFlag">
                  <div class="form-group">
                    <label class="col-md-5 control-label" style="padding-top: 7px;">POL(Port)<span style="color: red;">*</span> </label>
                      <div class="col-md-7">
       		            <selectivity list="polList" property="territory.polregion" 
						 id="polregion" data-ng-model="territory.polregion"  validation="required"
						 name="polregion" friendly-name="polregion"form-name="localForm" ></selectivity>
                     </div>
                  </div>
               </div>
               
               <div class="col-md-3" ng-if="ACFlag">
                  <div class="form-group">
                    <label class="col-md-5 control-label" style="padding-top: 7px;">POL(Port)<span style="color: red;">*</span> </label>
                      <div class="col-md-7">
       		            <selectivity list="polList" property="territory.polregion" 
						 id="polregion" data-ng-model="territory.polregion"  validation="required"
						 name="polregion" friendly-name="polregion"form-name="localForm" ></selectivity>
                     </div>
                  </div>
               </div>
     
     
     
               <div class="col-md-3">
                 <div class="form-group">
                   <label class="col-md-5 control-label" style="padding-top: 7px;">Territory Code </label>
                    <div class="col-md-7">
       		          <selectivity list="territoryList" property="territory.territorycode" id="territorycode"
					   ng-model="territory.territorycode"  name="territorycode"
					   friendly-name="territoryCode"></selectivity>
                    </div>
                 </div>
              </div>
    
               <div class="col-md-3" style="padding-top: 2px;">
                 <div class="form-group">
                   <label class="col-md-5 control-label" style="padding-top: 7px;">Year</label>
                    <div class="col-md-7"  style="    padding-top: 2%;">
       		          <selectivity list="yearList" property="territory.year" id="year"
						ng-model="territory.year"  name="year" 
						friendly-name="year"></selectivity>
                   </div>
                </div>
             </div>
    
             <div class="col-md-3" style="padding-top: 3px;">
               <div class="form-group">
                 <label class="col-md-5 control-label" style="padding-top: 7px;">Month</label>
                   <div class="col-md-7" style="    padding-top: 2%;">
       		         <selectivity list="monthList" property="territory.month" id="month"
						ng-model="territory.month"  name="month"  
						friendly-name="month"></selectivity>
  		           </div>
               </div>
            </div>
        <br><br>
        <br><br>
        <br>
      
             <div class="form-actions">
			   <div class="row">
				 <div class="col-md-12">
					<button class="btn btn-success" type="button" class="btn btn-success"
					  ng-click="territoryWiseSearch(territory)">
					  <i class="fa fa-save"></i> Search
                   </button>
						
					<security:authorize access="hasRole('${form_code}_${export}')">
					   <button class="btn btn-primary" type="button" ng-click="TerritorySummaryexportExcel()">
                         <span class="fa fa-file-excel-o"> </span> Export to Excel 
                          <a id="customerProfile" stype="display:none" href="filePath/Territory_wise_sheet.xlsx" 
                          download="Territory_wise_sheet.xlsx"></a></button>
                    </security:authorize> 
							
					<button class="btn btn-info" type="button" data-ng-click="reset()">
					   <i class="fa fa-undo"></i> Reset
					</button>
					
					<button class="btn btn-danger" type="button" data-ng-click="viewLogicPopup()">
								<i class="fa fa-bars"></i> LOGIC
							</button>
				</div>
			</div>
		</div>
     
     </div>
	
	 <div class="panel panel-default panel-default-list"st-persist="territoryTable" st-table="displayedCollection3" 
	    st-safe-src="territoryWise">	
	  <div class="panel-body " style="width: 100%;">		
		<div class="table-responsive" style="border: 1px solid #CCC;">
			<table class="table table-striped table-hover dataTable no-footer" style="width: 100%">
			   <thead class="dataTables-Main-Head" >
				  <tr>
					 <th rowspan="2" class="text-center" style="width: 1%"></th>
   					 <th rowspan="2" class="text-center" style="width: 20%;padding-bottom: 1.5%;padding-right: 3%;">Territory</th>
  					 <th colspan="4" class="text-center">Sales Allocation</th>
 					 <th colspan="4" class="text-center">Sales OutLook</th>
					</tr>
					<tr>
					 
  					 <th colspan="1" class="text-center" >D20</th>
					 <th colspan="1" class="text-center" >D40H</th>
					 <th colspan="1" class="text-center" >R40H</th>
					 <th colspan="1" class="text-center" >TEUS</th>
					 <th colspan="1" class="text-center" >D20</th>
					 <th colspan="1" class="text-center" >D40H</th>
					 <th colspan="1" class="text-center" >R40H</th>
					 <th colspan="1" class="text-center" >TEUS</th>
					 
					</tr>
				</thead>
 				
 				<tbody class="dataTables-Main-Body">
				   <tr  ng-repeat-start="Item in territoryWiseList">
									
					 <td class="accordion-toggle" class="text-center" ng-click="territoryWiseExpand(territory,Item.territorycode, $index)" 
					   data-parent="#accordion1" data-target="#row-{{$index}}" style="cursor: pointer !important;" data-toggle="collapse" 
					   id = "accrow-{{$index}}"><i class="fa fa-plus" aria-hidden="true"></i></td>
   					 <td class="text-left" >{{Item.territoryName}}</td>
    				 <td class="text-center" >{{Item.d20teus}}</td>
 					 <td class="text-center" >{{Item.d40teus}}</td>
					 <td class="text-center" >{{Item.r40teus}}</td>
 					 <td class="text-center" >{{Item.totalTeus}}</td>
					 <td class="text-center" >{{Item.dry20outlook}}</td>
					 <td class="text-center" >{{Item.dry40outlook}}</td>
					 <td class="text-center" >{{Item.reeferoutlook}}</td>
 					 <td class="text-center" >{{Item.teusoutlook}}</td>
 					 
    			  </tr>
								
					<tr ng-repeat-end>
					  <td colspan="14" class="noPadding">
						<div id="row-{{$index}}" class="accordian-body collapse collapsible ">
						  <div class="content1">
							<div class="table-responsive "style="border: 1px solid #CCC;">
							  <table class="table table-striped table-hover dataTable no-footer dtlTable" style="width: 100%">
								<thead>
								  <tr>
								   <th rowspan="2" class="text-center" style="width: 12%;padding-bottom: 1.5%;">POL</th>
   								   <th rowspan="2" class="text-center" style="width: 10%;padding-bottom: 1.5%;">POD</th>
   								   <th colspan="4" class="text-center" style="width: 39.6%;">Sales Allocation</th>
 					               <th colspan="4" class="text-center">Sales OutLook</th>
 					             </tr>
 					              <tr>
  								   <th colspan="1" class="text-center" style="width: 9.5%;">D20</th>
								   <th colspan="1" class="text-center" style="width: 10%;">D40H</th>
								   <th colspan="1" class="text-center" style="width: 10.2%;">R40H</th>
								   <th colspan="1" class="text-center" style="width: 10%;">TEUS</th>
								   <th colspan="1" class="text-center" style="width: 9.4%;">D20</th>
								   <th colspan="1" class="text-center" style="width: 10%;">D40H</th>
								   <th colspan="1" class="text-center" style="width: 9.9%;">R40H</th>
								   <th colspan="1" class="text-center" style="width: 10%;">TEUS</th>
								</tr>
 							</thead>
														
					     <tbody class="dataTables-Main-Body">
					         <tr  ng-repeat ="row in displayedCollection3">
 							    <td class="text-center" >{{row.polcode}}</td>
    							<td class="text-center">{{row.podcode}}</td>
 								<td class="text-center" >{{row.d20teus}}</td>
 							    <td class="text-center" >{{row.d40teus}}</td>
								<td class="text-center" >{{row.r40teus}}</td>
 								<td class="text-center" >{{row.totalTeus}}</td>
								<td class="text-center" >{{row.dry20outlook}}</td>
								<td class="text-center" >{{row.dry40outlook}}</td>
							    <td class="text-center" >{{row.reeferoutlook}}</td>
 								<td class="text-center" >{{row.teusoutlook}}</td>
							</tr>
							
							<tr style="background-color: #1c0669; color:white !important"> 
                                <td colspan="2" class="text-center ">Total </td>
 								<td class="text-center">{{totald20teus}}</td>
								<td class="text-center">{{totald40teus}}</td>
								<td class="text-center">{{totalr40teus}}</td>
								<td class="text-center">{{totalteusAmt}}</td>
								<td class="text-center">{{totald20teusOutLook}}</td>
								<td class="text-center">{{totald40teusOutLook}}</td>
								<td class="text-center">{{totalr40teusOutLook}}</td>
								<td class="text-center">{{totalteusAmtOutLook}}</td>
							</tr>
						</tbody>				
					  </table>
				   </div>
			    </div>
			    <footer class="panel-footer" style="padding: 0px;">
	               <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
	           </footer>	
			</div>
		</td>
	 </tr>
	 
	 <tr style="background-color: #1c0669 !important; color:white !important">
	  <td colspan="2" class="text-center ">Total </td>
	  <td class="text-center">{{totald20}}</td>
	  <td class="text-center">{{totald40}}</td>
	  <td class="text-center">{{totalr40}}</td>
	  <td class="text-center">{{totalteus}}</td>
	  <td class="text-center">{{totald20OutLook}}</td>
	  <td class="text-center">{{totald40OutLook}}</td>
	  <td class="text-center">{{totalr40OutLook}}</td>
	  <td class="text-center">{{totalteusOutLook}}</td>
	 </tr>
	 
	 
	   
 </tbody>
</table>
  </div>
</div>
</div>
</tab>
		
	 <!--All Territory Allocation-->
		
		<tab heading="All Territory Allocation" ng-click="allTerrAlloc()"  ng-if="CCFlag || LCFlag || ACFlag  || RCFlag ">
		
		   <div class="row "style="padding-top: 8px;">

                <div class="col-md-3"  >
                  <div class="form-group">
                    <label class="col-md-5 control-label" style="padding-top: 7px;">Region</label>
                      <div class="col-md-7">
                        <selectivity list="regionlist" property="territory.region" id="region"
						  ng-model="territory.region" name="region" 
						  friendly-name="Region" disabled="TCFlag ||LCFlag || CCFlag || ACFlag"></selectivity>
                      </div>
                   </div>
                </div> 
     
                <div class="col-md-3">
                  <div class="form-group">
                     <label class="col-md-5 control-label" style="padding-top: 7px;">Country</label>
                       <div class="col-md-7">
                         <selectivity list="countryList" property="territory.country"
							id="country" ng-model="territory.country" data-toggle="tooltip" 
							title="Please Enter Country" 
							name="country" friendly-name="Country" disabled="TCFlag || LCFlag || ACFlag"></selectivity>  
                       </div>
                   </div>
                </div> 
                
  		        <div class="col-md-3" ng-if="!ACFlag">
                  <div class="form-group">
                    <label class="col-md-5 control-label" style="padding-top: 7px;">POL(Port)<span style="color: red;">*</span></label>
                      <div class="col-md-7">
       		            <selectivity list="polList" property="territory.polregion" 
						 id="polregion" data-ng-model="territory.polregion"  validation="required"
						 name="polregion" friendly-name="polregion"form-name="localForm" ></selectivity>
                     </div>
                  </div>
               </div>
               
               <div class="col-md-3" ng-if="ACFlag">
                  <div class="form-group">
                    <label class="col-md-5 control-label" style="padding-top: 7px;">POL(Port)</label>
                      <div class="col-md-7">
       		            <selectivity list="polList" property="territory.polregion" 
						 id="polregion" data-ng-model="territory.polregion"  validation="required"
						 name="polregion" friendly-name="polregion"form-name="localForm" ></selectivity>
                     </div>
                  </div>
               </div>
     
     
               <div class="col-md-3">
                 <div class="form-group">
                   <label class="col-md-5 control-label" style="padding-top: 7px;">Territory Code </label>
                    <div class="col-md-7">
       		          <selectivity list="territoryList" property="territory.territorycode" id="territorycode"
					   ng-model="territory.territorycode"  name="territorycode"
					   friendly-name="territoryCode"></selectivity>
                    </div>
                 </div>
              </div>
    
               <div class="col-md-3" style="padding-top: 2px;">
                 <div class="form-group">
                   <label class="col-md-5 control-label" style="padding-top: 7px;">Year</label>
                    <div class="col-md-7"  style="    padding-top: 2%;">
       		          <selectivity list="yearList" property="territory.year" id="year"
						ng-model="territory.year"  name="year"  validation="required"
						friendly-name="year"></selectivity>
                   </div>
                </div>
             </div>
    
             <div class="col-md-3" style="padding-top: 3px;">
               <div class="form-group">
                 <label class="col-md-5 control-label" style="padding-top: 7px;">Month</label>
                   <div class="col-md-7" style="    padding-top: 2%;">
       		         <selectivity list="monthList" property="territory.month" id="month"
						ng-model="territory.month"  name="month"  validation="required"
						friendly-name="month"></selectivity>
  		           </div>
               </div>
            </div>
        <br><br>
        <br><br>
        <br>
      
             <div class="form-actions">
			   <div class="row">
				 <div class="col-md-12">
					<button class="btn btn-success" type="button" class="btn btn-success"
					  ng-click="territoryAllSearch(territory)">
					  <i class="fa fa-save"></i> Search
                   </button>
						
					<security:authorize access="hasRole('${form_code}_${export}')">
					   <button class="btn btn-primary" type="button" ng-click="TerritorySummaryexportExcel1()">
                         <span class="fa fa-file-excel-o"> </span> Export to Excel 
                          <a id="Allocation" stype="display:none" href="filePath/All_Territory_Allocation.xlsx" 
                          download="All_Territory_Allocation.xlsx"></a></button>
                    </security:authorize> 
							
					<button class="btn btn-info" type="button" data-ng-click="reset()">
					   <i class="fa fa-undo"></i> Reset
					</button>
					
					<button class="btn btn-danger" type="button" data-ng-click="viewLogicPopup()">
								<i class="fa fa-bars"></i> LOGIC
							</button>
				</div>
			</div>
		</div>
     
     </div>
	
	<div class="panel panel-default panel-default-list"st-persist="territoryTable" st-table="displayedCollection2" st-safe-src="terrAllocationAllReport">	
		<div class="table-responsive" >
		  <div class="panel-body" style="height:500px">
				<div class="row" id="items">
				     
						<table class="table table-striped b-t b-light" >
							<thead Style="z-index: 10;top: 0;position: sticky;">
							
							  
								<tr>
									
									<th colspan=2 class="text-center first-col" style="width:1%;z-index: 1;left: 0;position: sticky;">
									   <span>TERRITORY</span>
									</th>
									
									
									
									<th class="text-center" ng-repeat="(trIndex,row) in territorycodeList">
										<span > {{row.salesperson}}</span>
									
									</th>
								</tr>
								
								<tr>
								
								<th class="text-center first-col" style="width:1%;z-index: 1;left: 0;position: sticky;">POL</th>
									
								<th class="text-center first-col" style="width:1%;z-index: 1;left: 0;position: sticky;">POD</th>
								
									<th  ng-repeat="(trIndex,row) in territorycodeList" style="padding: 0px; vertical-align: middle;">
										<table style="width: 100%">
											<tr>
												<td style="width: 44%">
												<table >
												
										
											<tr>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 55px" class="text-center">D20 </td>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 65px" class="text-center">D40H</td>
											<td colspan=1 style="border: 0px;border-right: 1px solid #dddd;width: 60px" class="text-center">R40H</td>
											<td colspan=1 style="border: 0px; width: 55px" class="text-center">TEUS</td>
											</tr>
										</table></td>
												
											</tr>
										</table>
										
										
									</th>
								
									
								</tr> 
							</thead>
							 <tbody ng-repeat="(customercode,allocList) in terrAllocationAllReport" class="doi">
								<tr ng-if="allocList[0].podcode !== 'TOTAL'" >
									<td class = "first-col" style="z-index: 1;left: 0;position: sticky;  background: #1c0669;  color :white;" >
										<div class="row">
											<div class="col-xs-18">
												
												 <label class="text-center "  style="width: 100px"
												data-ng-model="row.terrcode" name="terrcode{{trIndex}}">&nbsp;{{allocList[0].polcode}}
											</label> 
													
											</div>
										</div>
									
									</td>
									
									<td class = "first-col" style="z-index: 1;left: 0;position: sticky;  background: #1c0669;  color :white;" >
										<div class="row">
											<div class="col-xs-18">
												
												 <label class="text-center "  style="width: 100px"
												data-ng-model="row.terrcode" name="terrcode{{trIndex}}">&nbsp;{{allocList[0].podcode}}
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
													data-ng-model="row.totalTeus" name="totalTeus{{index1}} " ng-change = "calTotalD20('totalTeus' , trIndex); TotalLoadingD20(row.customer,trIndex,'totalteus'); replaceEmptyLiteral(row.customer, trIndex);varianceTotal()"
													 /></td>
											</tr>
										</table>
									</td>
								
								
								</tr>
								
								
								
								
									
							</tbody>
							
							
							<tbody ng-repeat="(customercode,allocList) in terrAllocationAllReport" class="doi">
								<tr ng-if="allocList[0].podcode == 'TOTAL'" >
									<td class = "first-col" style="z-index: 1;left: 0;position: sticky;  background: #1c0669;  color :white;" >
										<div class="row">
											<div class="col-xs-18">
												
												 <label class="text-center "  style="width: 100px"
												data-ng-model="row.terrcode" name="terrcode{{trIndex}}">&nbsp;{{allocList[0].polcode}}
											</label> 
													
											</div>
										</div>
									
									</td>
									
									<td class = "first-col" style="z-index: 1;left: 0;position: sticky;  background: #1c0669;  color :white;" >
										<div class="row">
											<div class="col-xs-18">
												
												 <label class="text-center "  style="width: 100px"
												data-ng-model="row.terrcode" name="terrcode{{trIndex}}">&nbsp;{{allocList[0].podcode}}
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
													data-ng-model="row.totalTeus" name="totalTeus{{index1}} " ng-change = "calTotalD20('totalTeus' , trIndex); TotalLoadingD20(row.customer,trIndex,'totalteus'); replaceEmptyLiteral(row.customer, trIndex);varianceTotal()"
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
		<footer class="panel-footer panel-footer-list" style="padding:0px;">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
		
		</tab> 
		
		<!--Territory POL to Region wise END -->
		
		</tabset>
		<!-- end widget content -->
	</div>
</div>
