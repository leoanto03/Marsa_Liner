<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="breadcrumb-wrapper ng-scope">
	<!-- <div class="panel-heading panel-heading-form font-bold"> -->
	<div class="panel panel-default panel-default-list" st-persist="territoryTable"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		
		<div class="row "style="padding-top: 8px;">

     
      <div class="col-md-12">
         <div class="col-md-3"  >
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;"> Region</label>
       <div class="col-md-7">
      <selectivity list="regionlist" property="territory.region" id="region"
										ng-model="territory.region" validation="required" name="region"
										friendly-name="Region" disabled="TCFlag || LCFlag || CCFlag || ACFlag"></selectivity>
       </div>
      </div>
     </div> 
     
     
     
     
     
       <div class="col-md-3"  ng-if="!CCFlag" >
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;"> Country</label>
       <div class="col-md-7">
     <selectivity list="countryList" property="territory.country"
										id="country" ng-model="territory.country" data-toggle="tooltip" title="Please Enter Country"
										name="country"	disabled="TCFlag || LCFlag  || ACFlag"
										></selectivity>   </div>
      </div>
     </div> 
     
      <div class="col-md-3"  ng-if="CCFlag" >
      <div class="form-group">
       <label class="col-md-5 control-label" style="    padding-top: 7px;"> Country</label>
       <div class="col-md-7">
     <selectivity list="conPropertyList" property="territory.country"
										id="country" ng-model="territory.country" data-toggle="tooltip" title="Please Enter Country"
										name="country"	
										></selectivity>   </div>
      </div>
     </div> 
     
      <div class="col-md-3" ng-if="!ACFlag">
      <div class="form-group">
       <label class="col-md-5 control-label" style="padding-top: 7px;">Port</label>
       <div class="col-md-7">
       		<selectivity list="portList" property="territory.location" id="location"
										ng-model="territory.location"  name="location"
									friendly-name="location" ></selectivity>
       </div>
      </div>
     </div>
     
       <div class="col-md-3" ng-if="ACFlag">
      <div class="form-group">
       <label class="col-md-5 control-label" style="padding-top: 7px;">Port</label>
       <div class="col-md-7">
       		<selectivity list="agentPortList" property="territory.location" id="location"
										ng-model="territory.location"  name="location"
									friendly-name="location" ></selectivity>
       </div>
      </div>
     </div>
     
     <div class="col-md-3">
     	<p style="color:red;"> Note: Region, Country, Territory Code For List Search.<br>
     									Year, Month, Type For BL search.</p>
     </div>
     
    </div>
    
    <div class="col-md-12">
    
      <div class="col-md-3" style=" padding-top: 10px;">
      <div class="form-group">
       <label class="col-md-5 control-label" style="padding-top: 7px;">Year</label>
       <div class="col-md-7">
       		<selectivity list="yrList" property="territory.year" id="year"
										ng-model="territory.year"  name="year"
									friendly-name="year"></selectivity>
       </div>
      </div>
     </div>
     
     
     <div class="col-md-3" style="padding-top: 10px;">
      <div class="form-group">
       <label class="col-md-5 control-label" style="padding-top: 7px;">Month</label>
       <div class="col-md-7">
       		<select  class="form-control" id="monthID" multiple="multiple" name="month"
											ng-model="territory.monthy"
											ng-options="option.text for option in monList"
											friendly-name="monthID"  ng-change="monFilt(territory)"  data-dropdownmultiselect>
  										</select>
       </div>
      </div>
     </div>
    
  		<div class="col-md-3"  style="padding-top: 10px;">
      <div class="form-group">
       <label class="col-md-5 control-label" style="padding-top: 7px;">Territory Code</label>
       <div class="col-md-7">
       		<selectivity list="territoryList" property="territory.territoryCode" id="territoryCode"
										ng-model="territory.territoryCode"  name="territoryCode"
									friendly-name="territoryCode" disabled="TCFlag"></selectivity>
       </div>
      </div>
     </div>
    
     <div class="col-md-3" style="padding-top: 10px;">
      <div class="form-group">
       <label class="col-md-5 control-label" style="padding-top: 7px;">Type</label>
       <div class="col-md-7">
       		<selectivity list="typeList" property="territory.type" id="type"
										ng-model="territory.type"  name="type"
									friendly-name="type"></selectivity>
       </div>
      </div>
     </div>
       
		
		</div>    
        
     <div class="col-md-12">
     
     <div class="col-md-5" style="padding-top:1%">	
		      <div class="form-group">
			   <label class="col-md-5 control-label">  Inactive Territories </label>
					        <div class="col-md-7" style="    margin-left: -16%;  margin-top: -2%;">
					         <div class="checkbox">
										<label class="i-checks"> <input type="checkbox"
											 class="checkbox style-0" name="inActive"											
												
											ng-click="inActivefun()"
											ng-model="territory.isActive" /> <i></i>
										</label>
									</div>
					        </div>
					      
					       </div>	  
					    </div>  
					    
					   <!--  <div class="col-md-3" style="padding-top: 10px;">	
		      <div class="form-group">			ng-change="check(territory.inac)"
					        <label class="col-md-5 control-label" style="padding-top: 7px;" >
					         In Active Territory 
					        </label>
					        <div class="col-md-3">
					         <div class="checkbox" >
					          <label class="i-checks">
					           <input type="checkbox" class="checkbox style-0"  name="In Active" 
								ng-click="inActivefun()"	ng-true-value="'NN'"								
					            ng-model="territory.inac" >
					           <i></i>
					          </label>
					         </div>
					        </div>
					        
					    </div>	  
					    </div>   -->
     </div>
     
     
     <br>     <br>
         
    
    <br>     <br>
          <br>
    
      <br>
      
      <div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" 
							ng-disabled="checkmap"
								class="btn btn-success"
								ng-click="getSearch(territory)">
								<i class="fa fa-save"></i> Search

							</button>
							
						<button class="btn btn-info" type="button"
								data-ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							
							<button class="btn btn-primary" type="button" data-ng-click="exportExcel()">
								<span class="fa fa-file-excel-o"> </span>Export Excel 
								  <a id="Export" stype="display:none" href="filePath/TERRITORY_LIST.xlsx" 
								      download="TERRITORY_LIST.xlsx"></a>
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
						<th class="sorting width_10" st-sort="territoryCode">Territory Code</th>
						<th  class="sorting width_10" st-sort="region">Region</th>
						<th   class="sorting width_10" st-sort="territoryCode">Country</th>
 						<th class="sorting width_10" st-sort="location" >Port</th>
 						<th class="sorting width_10" st-sort="locationcategory">Location Category</th>
 						<th class="sorting width_11" st-sort="territoryPerson">Territory Sales Person</th>
 						<th class="sorting width_10" st-sort="territoryHead" style="text-align:center;">Customer Base</th>
 						<!-- <th class="sorting width_10" st-sort="territoryHead" style="text-align:center;" ng-if="!territory.isActive">Active Customer </th>
 						<th class="sorting width_10" st-sort="territoryHead" style="text-align:center;" ng-if="!territory.isActive">Deactivated Customer</th> -->
 						<th class="sorting width_10" st-sort="territoryHead" style="text-align:center;">Active Customer (over 8 weeks)</th>
 						<th class="sorting width_10" st-sort="territoryHead">Territory Sales Head</th>
						
							
							<!-- <th class="sorting width_10" st-sort="description">Description </th> -->
							<th class="width_5 text-center table-heading">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body" >
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							data-ng-repeat="territory in displayedCollection">
							<td class="sorting" ng-if="territory.isActive==true"><a ng-click="viewTerriCo(territory.territoryCode)" style="text-transform: uppercase;">
 								  <span   tooltip="{{territory.territoryCode}}" class="tool-tip-span font-blue">{{territory.territoryCode}}</span>
								</td>
								  
						  <td class="font-red" ng-if="territory.isActive==false" > {{territory.territoryCode}}</td>
						  
 							<td    class="sorting" ng-if="territory.isActive==true"><a ng-click="regionView(territory.region,territory.country)">
							 <span tooltip="{{territory.region}}" class="tool-tip-span font-blue">{{territory.region}}</span>
							</td>
							  
							  <td class="font-red" ng-if="territory.isActive==false" > {{territory.region}}</td>
							 
 							 	<td   class="sorting" ng-if="territory.isActive==true"><a ng-click="countryView(territory.country,territory.region)">
 						  <span tooltip="{{territory.country}}" class="tool-tip-span font-blue">{{territory.country}}</span>
								</td>
								  
								  <td class="font-red" ng-if="territory.isActive==false" > {{territory.country}}</td>
								  
								    
                           <%--  <td class="sorting" ng-if="territory.isActive==true" >
 	                              <security:authorize access="hasRole('F6300_${view}')"> <a ng-click="viewloc(territory.locationCode)"><span  tooltip="{{territory.location}}" 
                                       class="tool-tip-span font-blue">{{territory.location}}</span> </a></security:authorize>
                                      </td>  --%>
                                      
                                      
                                       <td class="sorting width_14" ng-if="territory.isActive==true" >
                                      
														<div ng-repeat="item in territory.location.split(',')">
															<a ng-click="viewloc(item)">
		                                          				<span tooltip="{{item}}" class="tool-tip-span font-blue">{{item}}</span>
		      								     			</a>
		      								     		</div>
		      								     	</td> 
 
                            <td class="font-red" ng-if="territory.isActive==false" > {{territory.location}}</td>
 
 							<td class="sorting" ng-if="territory.isActive==true && territory.locationCategory == 'A'" style="color:  #0f766e;font-weight: bold;text-align:center;" >{{territory.locationCategory}}</td>
 							<td class="sorting" ng-if="territory.isActive==true && territory.locationCategory == 'B'" style="color:  #9900e6;font-weight: bold;text-align:center;" >{{territory.locationCategory}}</td>
 							<td class="sorting" ng-if="territory.isActive==true && territory.locationCategory == 'C'" style="color:  #ff6600;font-weight: bold;text-align:center;" >{{territory.locationCategory}}</td>
 							<td class="sorting" style="text-align:center;" ng-if="territory.isActive==false">-</td>
 							<td class="sorting" style="text-align:center;" ng-if="territory.isActive==true && territory.locationCategory == null">-</td>
							<td class="sorting" ng-if="territory.isActive==true">{{territory.territoryPerson}}</td>
							<td class="font-red" ng-if="territory.isActive==false" > {{territory.territoryPerson}}</td>
							
							<td class="sorting" style="text-align:center;" ng-if="territory.isActive==true">{{territory.custcount}}</td>
							<td class="font-red" style="text-align:center;" ng-if="territory.isActive==false" > {{territory.custcount}}</td>
							<!-- <td class="sorting" style="text-align:center;" ng-if="territory.isActive==true">{{territory.activecust}}</td>
							<td class="sorting" style="text-align:center;" ng-if="territory.isActive==true">{{territory.deactivecust}}</td> -->
							
							
							
							<!--GG <td class="sorting " style="text-align:center;"ng-if="territory.isActive==true" >{{territory.bookcust}}</td> -->
							<td class="sorting" style="text-align:center;" ng-if="territory.isActive==true">
							  <a ng-click="viewActiveCus(territory.territoryCode)" style="text-transform: uppercase;">
							    <span tooltip="{{territory.territoryCode}}" class="tool-tip-span font-blue">{{territory.bookcust}}</span>
							  </a>
							</td>

							
							
							<td class="sorting font-red" style="text-align:center;" ng-if="territory.isActive==false">{{territory.bookcust}}</td>
							<td class="sorting"  ng-if="territory.isActive==true">{{territory.territoryHead}}</td>
							<td class="font-red" ng-if="territory.isActive==false" > {{territory.territoryHead}}</td>
							
							<!-- <td class="sorting">{{territory.description}}</td> -->
							<td class=" td-actions text-center"  ng-if="territory.isActive==true">
							<span> <i class="fa fa-exchange custom text-success text" data-toggle="tooltip" title="Changes Sales Person" style="font-size:17px;color:green"
										data-ng-click="changesalesperson(territory.territoryCode,territory.territoryPerson, territory.region, territory.country, territory.location)"></i>
									</span>
							
									<span><i class="fa  fa-pencil text-success text" data-toggle="tooltip" title="Edit"
										data-ng-click="editRow(territory.territoryCode)"></i> </span>
							
								
								
									<span> <i class="fa fa-trash-o text-danger-dker text" data-toggle="tooltip" title="Delete"
										data-ng-click="deleteRow(territory.territoryCode,territory.territoryPerson)"></i>
									</span>
							
								
							
								 <span><i class="fa  fa-eye text-success text"
							      data-toggle="tooltip" title="View"
								data-ng-click="view(territory.territoryCode)"></i>	</span>
									
								
								</td>
								
								<td class=" td-actions text-center"  ng-if="territory.isActive==false">
							
								</td>
								
								
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list" style="padding:0px;">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
		
		
		
		
		<!-- end widget content -->
	</div>
</div>
</div>