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
	   <%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
	<form name="creditNoteForm" class="form-horizontal" novalidate>
		<tabset> 
		  <tab heading="Liner v/s Allocation">
		    <br>
		  <div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						
                        <div class="col-md-3" >
				                 <div class="form-group">
				                    <label class="col-md-5 control-label">From Region </label>
				                  <div class="col-md-7">
				                    <selectivity list="regionlist" property="territory.region" id="region"
									  ng-model="territory.region" validation="required" name="region"
									  friendly-name="Region" disabled="true"></selectivity>
				                  </div>
				              </div>
		     	          </div> 
		     	
		     	
		     	
		     	
		     	   <div class="col-md-3">
				              <div class="form-group">
				               <label class="col-md-5 control-label"> Country </label>
				             <div class="col-md-7">
				     		    <selectivity list="countryList" property="territory.country" id="country" ng-model="territory.country" 
								   data-toggle="tooltip" title="Please Enter Country"name="country" disabled="true">
							</selectivity>   
						    </div>
				          </div>
		     	      </div>  
		     	      
		     	     
		     	
		     	<div class="col-md-3">
				         <div class="form-group">
						    <label class="col-md-5 control-label">POL </label>
						 <div class="col-md-7">
							<selectivity list="polList" property="territory.polregion"id="polregion" data-ng-model="territory.polregion"
								name="polregion" validation="required"friendly-name="polregion"form-name="localForm" disabled="true"></selectivity>
						</div>
				     </div>
		     	  </div> 
		     	  
		     	  
		     	  <div class="col-md-3">
				         <div class="form-group">
						    <label class="col-md-5 control-label">POD </label>
						 <div class="col-md-7">
							<selectivity list="polList" property="territory.podregion"id="polregion" data-ng-model="territory.podregion"
								name="podregion" validation="required"friendly-name="podregion"form-name="localForm" disabled="true"></selectivity>
						</div>
				     </div>
		     	  </div> 
		     	
		     	       
                    <div class="col-md-3" >
                          <div class="form-group">
                             <label class="col-md-5 control-label">Year </label>
                           <div class="col-md-7">
       		                  <selectivity list="yearList" property="territory.year" id="year"ng-model="territory.year" 
       		                     name="year" friendly-name="year" disabled="true"></selectivity>
                          </div>
                        </div>
                     </div>
    
     
                      
     
                    <div class="col-md-3">
                         <div class="form-group">
                            <label class="col-md-5 control-label" style="padding-top: 5px;">Month </label>
                          <div class="col-md-7">
                              <selectivity list="monthList" property="territory.month" id="month"
	                            ng-model="territory.month"  name="month"friendly-name="month" disabled="true"></selectivity>
  		                    </div>
                          </div>
                       </div>
                  </div>
				
			
      </div>
      
        <div class="panel-body padding-10">
			<div class="table-responsive" style=" border: 1px solid #CCC;">
			   
			   <div class="panel panel-default panel-default-form">
	             <div class="col-sm-12" >
	               <span><b>LINER OUTLOOK</b></span>
	             </div>
	          </div>
	          
				<table class="table table-striped b-t b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head" style="background-color: #e2e2e2;">
						   <tr>
						        <th colspan=1 class="width_5 text-center first-col"></th>
						        <th ng-if="podFlag" colspan=1 class="width_5 text-center first-col"></th>
								<th colspan=3 class="width_5 text-center">TEUS</th>
								<th colspan=1 class="width_5 text-center first-col"></th>
						  </tr>
						
						   <tr>
						        <th colspan=1 class="width_5 text-center first-col">POL</th>
						        <th ng-if="podFlag" colspan=1 class="width_5 text-center first-col">POD</th>
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center first-col">Total TEUS</th>
						  </tr>
					</thead>
					
					<tbody class="dataTables-Main-Body">
						   <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" data-ng-repeat="row in rowCollection">
							    <td class="sorting" style="text-align:center;">{{row.pol}}</td>
							    <td ng-if="podFlag" class="sorting" style="text-align:center;">{{row.pod}}</td>
							    <td class="sorting" style="text-align:center;">{{row.dfteuD20}}</td>
							    <td class="sorting" style="text-align:center;">{{row.dfteuD40H}}</td>
							    <td class="sorting" style="text-align:center;">{{row.dfteuR40H}}</td>
							    <td class="sorting" style="text-align:center;">{{row.totalTeus}}</td>
						 </tr>
							
							<tr  style = " background: #1c0669;  color :white;">
							
							   <td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
								 <div class="row" style="text-align: center;">
									<div class="col-xs-12">
										<label class="control-label" align="left"style="color: white;">Liner Total</label>
                                    </div>
								</div> 
							 </td>
							
							<td ng-if="podFlag" class="text-center"></td>
							<td class="text-center">{{totald20teus}}</td>
						    <td class="text-center">{{totald40teus}}</td>
						    <td class="text-center">{{totalr40teus}}</td>
						    <td class="text-center">{{totalAmt}}</td>
 						   
						    </tr>
						    
						    <tr  style = " background: #1c0669;  color :white;">
							
							  <td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
								<div class="row" style="text-align: center;">
								  <div class="col-xs-12">
									 <label class="control-label" align="left" style="color: white;">(Volume Variation : Allocation Total - Liner Total)</label></div>
									</div> 
								</td>
							         <td ng-if="podFlag" class="text-center"></td>
							         <td class="text-center">{{vartotald20}}</td>
						             <td class="text-center">{{vartotald40}}</td>
						             <td class="text-center">{{vartotalr40}}</td>
						             <td class="text-center">{{vartotalAmt}}</td>
						    </tr>
						    
					</tbody>
				</table>
			</div>
		</div>
      
     
		
		<br>
		
		
		<div class="panel-body padding-10">
			<div class="table-responsive" style=" border: 1px solid #CCC;">
			
			   <div class="panel panel-default panel-default-form">
	             <div class="col-sm-12" >
	               <span><b>TERRITORY ALLOCATION</b></span>
	             </div>
	          </div>
	          
				<table class="table table-striped b-t b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head" style="background-color: #e2e2e2;">
						    <tr>
								<th colspan=1 class="width_5 text-center first-col"></th>
								<th colspan=3 class="width_5 text-center">TEUS</th>
								<th colspan=1 class="width_5 text-center first-col"></th>

							</tr>

							<tr>
								<th colspan=1 class="width_5 text-center first-col">Territory Code - Sales Person </th>
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center first-col">Total TEUS</th>
							</tr>
					</thead>
					
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" data-ng-repeat="territoryrow in outLookMap">
							<td class="sorting" style="text-align:center;">{{territoryrow.territoryName}}</td>
							<td class="sorting" style="text-align:center;">{{territoryrow.d20teus}}</td>
							<td class="sorting" style="text-align:center;">{{territoryrow.d40teus}}</td>
							<td class="sorting" style="text-align:center;">{{territoryrow.r40teus}}</td>
							<td class="sorting" style="text-align:center;">{{territoryrow.totalteus}}</td>
						</tr>
						
						<tr  style = " background: #1c0669;  color :white;">
						   <td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
							  <div class="row" style="text-align: center;">
								<div class="col-xs-12">
								  <label class="control-label" align="left"style="color: white;">Allocation Total</label></div>
								</div> 
							</td>
							
							<td class="text-center">{{totald20teusTA}}</td>
						    <td class="text-center">{{totald40teusTA}}</td>
						    <td class="text-center">{{totalr40teusTA}}</td>
						    <td class="text-center">{{totalteusAmtTA}}</td>
 						    </tr>
 						    
					</tbody>
				</table>
			</div>
			
		</div>
		
		
		

		</tab>
		
		
		
		<tab heading="Allocation v/s Actual">
		
		
		 <br>
		  <div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						
                        <div class="col-md-3" >
				                 <div class="form-group">
				                    <label class="col-md-5 control-label">From Region </label>
				                  <div class="col-md-7">
				                    <selectivity list="regionlist" property="territory.region" id="region"
									  ng-model="territory.region" validation="required" name="region"
									  friendly-name="Region" disabled="true"></selectivity>
				                  </div>
				              </div>
		     	          </div> 
		     	
		     	
		     	
		     	
		     	   <div class="col-md-3">
				              <div class="form-group">
				               <label class="col-md-5 control-label"> Country </label>
				             <div class="col-md-7">
				     		    <selectivity list="countryList" property="territory.country" id="country" ng-model="territory.country" 
								   data-toggle="tooltip" title="Please Enter Country"name="country" disabled="true">
							</selectivity>   
						    </div>
				          </div>
		     	      </div>  
		     	      
		     	     
		     	
		     	<div class="col-md-3">
				         <div class="form-group">
						    <label class="col-md-5 control-label">POL </label>
						 <div class="col-md-7">
							<selectivity list="polList" property="territory.polregion"id="polregion" data-ng-model="territory.polregion"
								name="polregion" validation="required"friendly-name="polregion"form-name="localForm" disabled="true"></selectivity>
						</div>
				     </div>
		     	  </div> 
		     	  
		     	 <div class="col-md-3">
				         <div class="form-group">
						    <label class="col-md-5 control-label">POD </label>
						 <div class="col-md-7">
							<selectivity list="polList" property="territory.podregion"id="polregion" data-ng-model="territory.podregion"
								name="podregion" validation="required"friendly-name="podregion"form-name="localForm" disabled="true"></selectivity>
						</div>
				     </div>
		     	  </div> 
		     	       
                    <div class="col-md-3" >
                          <div class="form-group">
                             <label class="col-md-5 control-label">Year </label>
                           <div class="col-md-7">
       		                  <selectivity list="yearList" property="territory.year" id="year"ng-model="territory.year" 
       		                     name="year" friendly-name="year" disabled="true"></selectivity>
                          </div>
                        </div>
                     </div>
    
     
                      
     
                    <div class="col-md-3">
                         <div class="form-group">
                            <label class="col-md-5 control-label" style="padding-top: 5px;">Month </label>
                          <div class="col-md-7">
                              <selectivity list="monthList" property="territory.month" id="month"
	                            ng-model="territory.month"  name="month"friendly-name="month" disabled="true"></selectivity>
  		                    </div>
                          </div>
                       </div>
                  </div>
				
			
      </div>
      
      
         <div class="panel-body padding-10">
			<div class="table-responsive" style=" border: 1px solid #CCC;">
			   
			   <div class="panel panel-default panel-default-form">
	             <div class="col-sm-12" >
	               <span><b>LINER OUTLOOK</b></span>
	             </div>
	          </div>
	          
				<table class="table table-striped b-t b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head" style="background-color: #e2e2e2;">
						   <tr>
						        <th colspan=1 class="width_5 text-center first-col"></th>
						        <th ng-if="podFlag" colspan=1 class="width_5 text-center first-col"></th>
								<th colspan=3 class="width_5 text-center">TEUS</th>
								<th colspan=1 class="width_5 text-center first-col"></th>
						  </tr>
						
						   <tr>
						        <th colspan=1 class="width_5 text-center first-col">POL</th>
						        <th ng-if="podFlag"colspan=1 class="width_5 text-center first-col">POD</th>
								<th colspan=1 class="width_5 text-center">D20</th>
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th>
								<th colspan=1 class="width_5 text-center first-col">Total TEUS</th>
						  </tr>
					</thead>
					
					<tbody class="dataTables-Main-Body">
						   <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" data-ng-repeat="row in rowCollection">
							    <td class="sorting" style="text-align:center;">{{row.pol}}</td>
							    <td ng-if="podFlag" class="sorting" style="text-align:center;">{{row.pod}}</td>
							    <td class="sorting" style="text-align:center;">{{row.dfteuD20}}</td>
							    <td class="sorting" style="text-align:center;">{{row.dfteuD40H}}</td>
							    <td class="sorting" style="text-align:center;">{{row.dfteuR40H}}</td>
							    <td class="sorting" style="text-align:center;">{{row.totalTeus}}</td>
						 </tr>
							
							<tr  style = " background: #1c0669;  color :white;">
							
							   <td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
								 <div class="row" style="text-align: center;">
									<div class="col-xs-12">
										<label class="control-label" align="left"style="color: white">Liner Total</label>
                                    </div>
								</div> 
							 </td>
							<td ng-if="podFlag" class="text-center"></td>
							<td class="text-center">{{totald20teus}}</td>
						    <td class="text-center">{{totald40teus}}</td>
						    <td class="text-center">{{totalr40teus}}</td>
						    <td class="text-center">{{totalAmt}}</td>
 						   
						    </tr>
						    
						    <!-- <tr  style = " background: #1c0669;  color :white;">
							
							  <td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
								<div class="row">
								  <div class="col-xs-12">
									 <label class="control-label" align="left" style="color: white;padding-left: 28%;">Volume Variation</label></div>
									</div> 
								</td>
							
							         <td class="text-center">{{vartotald20}}</td>
						             <td class="text-center">{{vartotald40}}</td>
						             <td class="text-center">{{vartotalr40}}</td>
						             <td class="text-center">{{vartotalAmt}}</td>
						    </tr> -->
						    
					</tbody>
				</table>
			</div>
		</div>
      
     
		
		<br>
		
			
                <div class="panel-body padding-10">
			<div class="table-responsive" style=" border: 1px solid #CCC;">
				<table class="table table-striped b-t b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head" style="background-color: #e2e2e2;">
						    <tr>
						        <th colspan=1 class="width_18 text-center first-col"></th>
								<th colspan=4 class="width_5 text-center">Territory Allocation</th>
								<th colspan=4 class="width_5 text-center">Sales OutLook</th>
								<th colspan=4 class="width_5 text-center">Actuals </th> 
								<th colspan=4 class="width_5 text-center first-col">Sales OutLook v/s Allocation Variance</th>
								<th colspan=4 class="width_5 text-center first-col">Actuals v/s Sales OutLook Variance</th>
								
						  </tr>
						  
						  <tr>
								<th colspan=1 class="width_5 text-center first-col">Territory Code - Sales Person </th>
								
								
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
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" data-ng-repeat="territory in rowCollection1">
							
							<td class="sorting" style="text-align:center;">{{territory.salesperson}}</td>
						
							<td class="sorting" style="text-align:center;background-color: antiquewhite;">{{territory.d20teus}}</td>
							<td class="sorting" style="text-align:center;background-color: antiquewhite;">{{territory.d40teus}}</td>
							<td class="sorting" style="text-align:center;background-color: antiquewhite;">{{territory.r40teus}}</td>
							<td class="sorting" style="text-align:center;background-color: antiquewhite;">{{territory.totalTeus}}</td>
							
							<td class="sorting" style="text-align:center;background-color: #dbf7ff;">{{territory.dry20outlook}}</td>
							<td class="sorting" style="text-align:center;background-color: #dbf7ff;">{{territory.dry40outlook}}</td>
							<td class="sorting" style="text-align:center;background-color: #dbf7ff;">{{territory.reeferoutlook}}</td>
							<td class="sorting" style="text-align:center;background-color: #dbf7ff;">{{territory.teusoutlook}}</td>
							
							<td class="sorting" style="text-align:center;background-color: lavender;">{{territory.actd20}}</td>
							<td class="sorting" style="text-align:center;background-color: lavender;">{{territory.actd40h}}</td>
							<td class="sorting" style="text-align:center;background-color: lavender;">{{territory.actr40h}}</td>
							<td class="sorting" style="text-align:center;background-color: lavender;">{{territory.actteus}}</td>
							
							<td class="sorting" style="text-align:center;background-color:#ffffd3;'">{{territory.vard20}}</td>
							<td class="sorting" style="text-align:center;background-color: #ffffd3;">{{territory.vard40h}}</td>
							<td class="sorting" style="text-align:center;background-color: #ffffd3;">{{territory.varr40h}}</td>
							<td class="sorting" style="text-align:center;background-color: #ffffd3;">{{territory.varteus}}</td>
							
							<td class="sorting" style="text-align:center;background-color:#e2e2e2;">{{territory.vardry20outlook}}</td>
							<td class="sorting" style="text-align:center;background-color:#e2e2e2;">{{territory.vardry40outlook}}</td>
							<td class="sorting" style="text-align:center;background-color: #e2e2e2;">{{territory.varreeferoutlook}}</td>
							<td class="sorting" style="text-align:center;background-color: #e2e2e2;">{{territory.varteusoutlook}}</td>
							
						</tr>
						
						
						<tr  style = " background: #1c0669;  color :white;">
							
							
							 <td  class="width_5 first-col"style = " background: #1c0669;  color :white;"  >
								<div class="row" style="text-align: center;">
								  <div class="col-xs-12">
									<label class="control-label" align="center"style="color: white;">Grand Total</label></div>
								</div> 
							</td>
							
							<td class="text-center">{{totald20teusAcl}}</td>
						    <td class="text-center">{{totald40teusAcl}}</td>
						    <td class="text-center">{{totalr40teusAcl}}</td>
						    <td class="text-center">{{totalteusAmtAcl}}</td>
 						    
 						     <td class="text-center">{{totald20teusOut}}</td>
						    <td class="text-center">{{totald40teusOut}}</td>
						    <td class="text-center">{{totalr40teusOut}}</td>
						    <td class="text-center">{{totalteusAmtOut}}</td>
						    
 						    <td class="text-center">{{totald20teusAct}}</td>
						    <td class="text-center">{{totald40teusAct}}</td>
						    <td class="text-center">{{totalr40teusAct}}</td>
						    <td class="text-center">{{totalteusAmtAct}}</td>
						    
						    <td class="text-center">{{totald20teusVar}}</td>
						    <td class="text-center">{{totald40teusVar}}</td>
						    <td class="text-center">{{totalr40teusVar}}</td>
						    <td class="text-center">{{totalteusAmtVar}}</td>
						    
						    <td class="text-center">{{totald20teusVarOut}}</td>
						    <td class="text-center">{{totald40teusVarOut}}</td>
						    <td class="text-center">{{totalr40teusVarOut}}</td>
						    <td class="text-center">{{totalteusAmtVarOut}}</td>
						    
						    </tr>
						    
					</tbody>
				</table>
			</div>
		</div>

		
		

</tab>
		
		<!--Territory POL to Region wise END -->
		
		</tabset>
		
		
		 <div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							
						    <button class="btn btn-danger" type="button" class="btn btn-success" ng-click="cancel(territory,outLookMap)">
						          <i class="fa fa-close"></i> Cancel</button>
						          
						    </div>
					</div>
				</div>
				
		<!-- end widget content --></form></div>
	</div>
</div>
