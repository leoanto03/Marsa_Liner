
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
					<div class="col-sm-12 col-md-12 col-lg-12">
						

							 <div class="col-md-3" ng-if="!isEdit" >
				                 <div class="form-group">
				                    <label class="col-md-5 control-label">From Region </label>
				                  <div class="col-md-7">
				                    <selectivity list="regionlist" property="territory.region" id="region"
									  ng-model="territory.region" validation="required" name="region"
									  friendly-name="Region" disabled="TCFlag ||LCFlag || CCFlag || ACFlag"></selectivity>
				                  </div>
				              </div>
		     	          </div> 
		     	          
		     	          
		     	           <div class="col-md-3" ng-if="isEdit" >
				                 <div class="form-group">
				                    <label class="col-md-5 control-label">From Region </label>
				                  <div class="col-md-7">
				                    <selectivity list="regionlist" property="territory.region" id="region"
									  ng-model="territory.region" validation="required" name="region"
									  friendly-name="Region" disabled="true"></selectivity>
				                  </div>
				              </div>
		     	          </div> 
		     	
		     	
		     	
		                  <div class="col-md-3" ng-if="!isEdit && !CCFlag">
				              <div class="form-group">
				               <label class="col-md-5 control-label"> Country </label>
				             <div class="col-md-7">
				     		    <selectivity list="countryList" property="territory.country" id="country" ng-model="territory.country" 
								   data-toggle="tooltip" title="Please Enter Country"name="country" disabled="TCFlag || LCFlag || ACFlag">
							</selectivity>   
						    </div>
				          </div>
		     	      </div>  
		     	
		     	   <div class="col-md-3" ng-if="isEdit  && !CCFlag" >
				              <div class="form-group">
				               <label class="col-md-5 control-label"> Country </label>
				             <div class="col-md-7">
				     		    <selectivity list="countryList" property="territory.country" id="country" ng-model="territory.country" 
								   data-toggle="tooltip" title="Please Enter Country"name="country" disabled="true">
							</selectivity>   
						    </div>
				          </div>
		     	      </div>  
		     	      
		     	      
		     	      <div class="col-md-3" ng-if="!isEdit && CCFlag">
				              <div class="form-group">
				               <label class="col-md-5 control-label"> Country </label>
				             <div class="col-md-7">
				     		    <selectivity list="countryList" property="territory.country" id="country" ng-model="territory.country" 
								   data-toggle="tooltip" title="Please Enter Country"name="country" disabled="TCFlag || LCFlag || ACFlag">
							</selectivity>   
						    </div>
				          </div>
		     	      </div>  
		     	
		     	   <div class="col-md-3" ng-if="isEdit  && CCFlag" >
				              <div class="form-group">
				               <label class="col-md-5 control-label"> Country </label>
				             <div class="col-md-7">
				     		    <selectivity list="countryList" property="territory.country" id="country" ng-model="territory.country" 
								   data-toggle="tooltip" title="Please Enter Country"name="country" disabled="true">
							</selectivity>   
						    </div>
				          </div>
		     	      </div>  
		     	      
		     	      
		     	      <div class="col-md-3" ng-if="!isEdit && !ACFlag" >
				         <div class="form-group">
						    <label class="col-md-5 control-label">POL </label>
						 <div class="col-md-7">
							<selectivity list="polList" property="territory.polregion"id="polregion" data-ng-model="territory.polregion"
								name="polregion" validation="required"friendly-name="polregion"form-name="localForm" ></selectivity>
						</div>
				     </div>
		     	  </div> 
		     	
		     	
		     	<div class="col-md-3" ng-if="isEdit && !ACFlag" >
				         <div class="form-group">
						    <label class="col-md-5 control-label">POL </label>
						 <div class="col-md-7">
							<selectivity list="polList" property="territory.polregion"id="polregion" data-ng-model="territory.polregion"
								name="polregion" validation="required"friendly-name="polregion"form-name="localForm" disabled="true"></selectivity>
						</div>
				     </div>
		     	  </div> 
		     	  
		     	  
		     	   
		     	      <div class="col-md-3" ng-if="!isEdit && ACFlag" >
				         <div class="form-group">
						    <label class="col-md-5 control-label">POL </label>
						 <div class="col-md-7">
							<selectivity list="agentPortList" property="territory.polregion"id="polregion" data-ng-model="territory.polregion"
								name="polregion" validation="required"friendly-name="polregion"form-name="localForm" ></selectivity>
						</div>
				     </div>
		     	  </div> 
		     	
		     	
		     	<div class="col-md-3" ng-if="isEdit && ACFlag" >
				         <div class="form-group">
						    <label class="col-md-5 control-label">POL </label>
						 <div class="col-md-7">
							<selectivity list="agentPortList" property="territory.polregion"id="polregion" data-ng-model="territory.polregion"
								name="polregion" validation="required"friendly-name="polregion"form-name="localForm" disabled="true"></selectivity>
						</div>
				     </div>
		     	  </div> 
		     	  
		     	
		     	<div class="col-md-3" ng-if="!isEdit" >
				   <div class="form-group">
					   <label class="col-md-5 control-label">POD</label>
					<div class="col-md-7">
                       <selectivity list="podList" property="territory.podregion" id="pod" ng-model="territory.podregion" 
                         validation="required" name="pod"friendly-name="Month"></selectivity>
					</div>
				   </div>
			    </div>
			    
			    
			     <div class="col-md-3" ng-if="isEdit" >
				   <div class="form-group">
					   <label class="col-md-5 control-label">POD</label>
					<div class="col-md-7">
                       <selectivity list="podList" property="territory.podregion" id="pod" ng-model="territory.podregion" 
                         validation="required" name="pod"friendly-name="Month" disabled="true"></selectivity>
					</div>
				   </div>
			    </div> 
			    
		     	        <div class="col-md-3" ng-if="!isEdit" >
                          <div class="form-group">
                             <label class="col-md-5 control-label">Year </label>
                           <div class="col-md-7">
       		                  <selectivity list="yearList" property="territory.year" id="year"ng-model="territory.year" 
       		                     name="year" friendly-name="year"></selectivity>
                          </div>
                        </div>
                     </div>
    
    
                    <div class="col-md-3" ng-if="isEdit" >
                          <div class="form-group">
                             <label class="col-md-5 control-label">Year </label>
                           <div class="col-md-7">
       		                  <selectivity list="yearList" property="territory.year" id="year"ng-model="territory.year" 
       		                     name="year" friendly-name="year" disabled="true"></selectivity>
                          </div>
                        </div>
                     </div>
    
     
                       <div class="col-md-3" ng-if="!isEdit" >
                         <div class="form-group">
                            <label class="col-md-5 control-label" style="padding-top: 5px;">Month </label>
                          <div class="col-md-7">
                              <selectivity list="monthList" property="territory.month" id="month"
	                            ng-model="territory.month"  name="month"friendly-name="month"></selectivity>
  		                    </div>
                          </div>
                       </div>
     
                    <div class="col-md-3" ng-if="isEdit" >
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
      
      
            <div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" ng-if="!isEdit" class="btn btn-success" ng-click="search(territory)">
								<i class="fa fa-save"></i> Search </button>
							
							<button class="btn btn-info" ng-if="!isEdit" type="button" data-ng-click="reset()">
								<i class="fa fa-undo"></i> Reset</button>
								
							<button class="btn btn-success" type="button" ng-if="!isEdit" class="btn btn-success" ng-click="save(territory,outLookMap)">
						          <i class="fa fa-save"></i> Save</button>
						    
						    <button class="btn btn-danger" type="button" class="btn btn-success" ng-click="cancel(territory,outLookMap)">
						          <i class="fa fa-close"></i> Cancel</button>
						          
						     <button class="btn btn-success" type="button" ng-if="isEdit" class="btn btn-success"  ng-click="update(territory,outLookMap)">
						          <i class="fa fa-save"></i> Update</button>
						          
						          
						          
							</div>
							<div>
							<button class="btn btn-danger" type="button" data-ng-click="viewLogicPopup()">
								<i class="fa fa-bars"></i> LOGIC
							</button>
							
							</div>
					</div>
				</div>
		
		
		     <div class="table-responsive tableFixed" style="border: 1px solid #CCC;">
			<div class="panel-body" style="width: 100%;">
				<div class="row" id="items">
				<table class="table table-striped b-t b-light HeaderFreeze">
				  <thead>
				    <tr>
				      <th colspan="1" class="width_5 text-center first-col"></th>
				      <th ng-if="podFlag" colspan="1" class="width_5 text-center first-col"></th>
				      <th colspan="{{containerTypelist.length}}" class="width_5 text-center">TEUS</th>
				      <th colspan="1" class="width_5 text-center first-col"></th>
				    </tr>
				
				    <tr>
				      <th colspan="1" class="width_5 text-center first-col">POL</th>
				      <th ng-if="podFlag" colspan="1" class="width_5 text-center first-col">POD</th>
				      <th ng-repeat="type in containerTypelist" class="width_5 text-center">
				        {{type.text}}
				      </th>
				      <th colspan="1" class="width_5 text-center first-col">Total TEUS</th>
				    </tr>
				  </thead>
				
				  <tbody class="dataTables-Main-Body">
				    <!-- Data rows -->
				    <tr ng-repeat="objlocation in rowCollection1" ng-class="$index % 2 == 0 ? 'even' : 'odd'">
				      <td class="width_5 first-col" style="background: #ddddf4;">
				        <div class="row text-center">
				          <div class="col-xs-12">
				            <label class="control-label" style="color:black;">{{objlocation.pol}}</label>
				          </div>
				        </div>
				      </td>
				
				      <td ng-if="podFlag" class="width_5 first-col" style="background: #ddddf4;">
				        <div class="row text-center">
				          <div class="col-xs-12">
				            <label class="control-label" style="color:black;">{{objlocation.pod}}</label>
				          </div>
				        </div>
				      </td>
				
				      <td ng-repeat="type in containerTypelist" class="width_5 text-center" style="background-color: #ffe4ec;">
				        <div class="row text-center">
				          <div class="col-xs-12">
				            <label class="control-label">{{totalTeusTA[type.text] || 0}}</label>
				          </div>
				        </div>
				      </td>
				
				      <td class="width_5 text-center" style="background-color: #ffe4ec;">
				        <div class="row text-center">
				          <div class="col-xs-12">
				            <label class="control-label">{{totalteusAmtTA}}</label>
				          </div>
				        </div>
				      </td>
				    </tr>
				
				    <!-- Liner Total Row -->
				    <tr style="background: #1c0669; color: white;">
				      <td class="width_5 first-col text-center">
				        <label class="control-label" style="color:white;">Liner Total</label>
				      </td>
				      <td ng-if="podFlag" class="text-center"></td>
				      <td ng-repeat="type in containerTypelist" class="text-center">
				        <label class="control-label" style="color:white;">{{total[type.text] || 0}}</label>
				      </td>
				      <td class="text-center">
				        <label class="control-label" style="color:white;">{{totalAmt}}</label>
				      </td>
				    </tr>
				
				    <!-- Volume Variation Row -->
				    <tr style="background: #1c0669; color: white;">
				      <td class="width_5 first-col text-left">
				        <label class="control-label" style="color:white;">Volume Variation = Allocation Total - Liner Total</label>
				      </td>
				      <td ng-if="podFlag" class="text-center"></td>
				      <td ng-repeat="type in containerTypelist" class="text-center">
				        <label class="control-label" style="color:white;">{{variation[type.text] || 0}}</label>
				      </td>
				      <td class="text-center">
				        <label class="control-label" style="color:white;">{{vartotalAmt}}</label>
				      </td>
				    </tr>
				  </tbody>
				</table>


               </div>
			</div>
		</div>
		
		
		<br>

		<div class="table-responsive tableFixed" style="border: 1px solid #CCC;" >
		  <div class="panel-body" style="width: 100%;">
				<div class="row" id="items">
						<table class="table table-striped b-t b-light" >
							
						 <thead Style="z-index: 10;top: 0;position: sticky;">
							<tr>
								<th colspan=1 class="width_5 text-center first-col"></th>
								<th colspan=12 class="width_5 text-center">Quantity</th>
								<!-- <th colspan=3 class="width_5 text-center">USD</th> -->
								<th class="width_5 text-center first-col"></th>

							</tr>

							<tr>
								<th colspan=1 class="width_5 text-center first-col">Territory Code - Sales Person </th>
								
								
								<th ng-repeat="type in containerTypelist" class="width_5 text-center">
								  {{type.text}}
								</th>

								
								<!-- <th colspan=1 class="width_5 text-center">D20</th>   
								<th colspan=1 class="width_5 text-center">D40H</th>
								<th colspan=1 class="width_5 text-center">R40H</th> -->
								<th colspan=1 class="width_5 text-center first-col">Total TEUS</th>
								
								
							</tr>
						</thead>
						
							 <tbody class="dataTables-Main-Body">
								<tr ng-repeat="(trIndex,row) in outLookMap" class="doi">
									<td class = "first-col" style="z-index: 1;left: 0;position: sticky;  background: #1c0669;  color :white;" >
										<div class="row">
											<div class="col-xs-18" style="text-align: center;">
												
												 <label class="text-center"  style="width: 400px;"
												data-ng-model="row.territorycode" name="territorycode{{trIndex}}">&nbsp;{{row.territoryName}}
											</label> 
													
											</div>
										</div>
									
									</td>
									
									
											
											<td ng-repeat="type in containerTypelist" style="width: 100px">
											  <input type="text" class="form-control" style="width: 100%;"
											    data-ng-model="row[type.text]"
											    name="{{type.text}}{{trIndex}}"
											    ng-change="calTotalTues(row.territorycode, trIndex, type.text)" />
											</td>
											<td style="width: 100px"><input type="text" class="form-control"  style="width: 100%;"
													data-ng-model="row.totalteus" name="totalteus{{index1}}" disabled="true"/></td>
											
											<!-- <td style="width: 100px" ><input type="text" class="form-control" style="width: 100%;" 
													data-ng-model="row.d20rev" name="d20rev{{index1}} "  ng-change = "calTotalTues(row.territorycode,trIndex,'d20rev')" /></td>
											
											<td style="width: 100px"><input type="text" class="form-control" style="width: 100%;" 
												data-ng-model="row.d40rev" name="d40rev{{index1}} "   ng-change = "calTotalTues(row.territorycode,trIndex,'d40rev')"/> </td>
											
											<td style="width: 100px"><input type="text" class="form-control" style="width: 100%;" 
													data-ng-model="row.r40rev" name="r40rev{{index1}} "  ng-change = "calTotalTues(row.territorycode,trIndex,'r40rev')" /> </td>
											 -->
											
								</tr>
								
								<tr style="background: #1c0669; color: white;">
									  <td class="width_5 first-col" style="background: #1c0669; color: white;">
									    <div class="row" style="text-align: center;">
									      <div class="col-xs-12">
									        <label class="control-label" align="left" style="color: white;">
									          Allocation Total (TEUS)
									        </label>
									      </div>
									    </div> 
									  </td>
									
									  <td ng-repeat="type in containerTypelist" class="text-center" style="color: white;">
									    {{totalTeusTA[type.text] || 0}}
									  </td>
									
									  <td class="text-center" style="color: white;">
									    {{totalteusAmtTA}}
									  </td>
									</tr>
	
							</tbody>  
							
						</table>
					</div>
				</div>
		</div>
		
		<br>

		
		
		</form>
	</div>
</div>
</div>






