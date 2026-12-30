<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="breadcrumb-wrapper ng-scope">
	<!-- <div class="panel-heading panel-heading-form font-bold"> -->
	<div class="panel panel-default panel-default-list" st-persist="salesPlanTable"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		
		<div class="row "style="padding-top: 8px;">

     
               <div class="col-md-12">
                 <div class="col-md-3"   ng-if="!RCFlag">
                      <div class="form-group">
                        <label class="col-md-5 control-label" style="    padding-top: 7px;"> Region</label>
                          <div class="col-md-7">
                             <selectivity list="regionlist" property="plancalen.region" id="region"
								ng-model="territory.region" validation="required" name="region"
								friendly-name="Region"  disabled="TCFlag || LCFlag || CCFlag || ACFlag"></selectivity>
                        </div>
                   </div>
                </div> 
                
                 <div class="col-md-3"   ng-if="RCFlag">
                      <div class="form-group">
                        <label class="col-md-5 control-label" style="    padding-top: 7px;"> Region</label>
                          <div class="col-md-7">
                             <selectivity list="regionlist" property="plancalen.region" id="region"
								ng-model="territory.region" validation="required" name="region"
								friendly-name="Region" ></selectivity>
                        </div>
                   </div>
                </div> 
                
                <div class="col-md-3"  ng-if="!CCFlag" >
                   <div class="form-group">
                     <label class="col-md-5 control-label" style="    padding-top: 7px;"> Country</label>
                       <div class="col-md-7">
                          <selectivity list="countryList" property="plancalen.country"
										id="country" ng-model="plancalen.country" data-toggle="tooltip" title="Please Enter Country"
										name="country"	 disabled="TCFlag ||LCFlag || CCFlag  || ACFlag"></selectivity>   
						</div>
                    </div>
                 </div> 
                 
                  <div class="col-md-3"  ng-if="CCFlag" >
                   <div class="form-group">
                     <label class="col-md-5 control-label" style="    padding-top: 7px;"> Country</label>
                       <div class="col-md-7">
                          <selectivity list="countryList" property="plancalen.country"
										id="country" ng-model="plancalen.country" data-toggle="tooltip" title="Please Enter Country"
										name="country"></selectivity>   
						</div>
                    </div>
                 </div> 
     
     
               <div class="col-md-3" ng-if="!ACFlag">
                 <div class="form-group">
                   <label class="col-md-5 control-label" style="padding-top: 7px;">Port</label>
                      <div class="col-md-7">
       		             <selectivity list="portList" property="plancalen.location" id="location"
										ng-model="plancalen.location"  name="location"
									friendly-name="location" ></selectivity>
                         </div>
                    </div>
                  </div>
             
             
             <div class="col-md-3" ng-if="ACFlag">
                 <div class="form-group">
                   <label class="col-md-5 control-label" style="padding-top: 7px;">Port</label>
                      <div class="col-md-7">
       		             <selectivity list="portList" property="plancalen.location" id="location"
										ng-model="plancalen.location"  name="location"
									friendly-name="location" ></selectivity>
                         </div>
                    </div>
                  </div>
             </div>
    
         <div class="col-md-12">
    
           <div class="col-md-3" style=" padding-top: 10px;">
              <div class="form-group">
                <label class="col-md-5 control-label" style="padding-top: 7px;">Year</label>
                   <div class="col-md-7">
       		          <selectivity list="yrList" property="plancalen.year" id="year"
										ng-model="plancalen.year"  name="year"
									friendly-name="year"></selectivity>
                    </div>
                 </div>
                </div>
     
               <div class="col-md-3" style="padding-top: 10px;">
                 <div class="form-group">
                    <label class="col-md-5 control-label">Month</label>
                       <div class="col-md-7">
       		               <selectivity list="monList" property="plancalen.month" id="month"
								ng-model="plancalen.month"  name="month"
								friendly-name="month"></selectivity>
  						</div>
                     </div>	
                  </div>
    
  		      <div class="col-md-3"  style="padding-top: 10px;">
                <div class="form-group">
				    <label class="col-md-5 control-label">Week</label>
					   <div class="col-md-7">
						 <select id="weeksearch" multiple="multiple" name="week"
							ng-model="plancalen.weeklyList"
							ng-options="option.text for option in weekList"
							friendly-name="weeksearch"  ng-change="weekfilter(plancalen,'Calender')" data-dropdownmultiselect>
						  </select>
					 </div>
				  </div>
               </div>
    
              <!-- <div class="col-md-3" style="padding-top: 10px;">
                <div class="form-group">
                   <label class="col-md-5 control-label" style="padding-top: 7px;">Type</label>
                     <div class="col-md-7">
       		           <selectivity list="typeList" property="plancalen.type" id="type"
										ng-model="plancalen.type"  name="type"
									friendly-name="type"></selectivity>
                       </div>
                     </div>
                  </div> -->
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
								ng-click="getSearch(plancalen)">
								<i class="fa fa-save"></i> Search

							</button>
							
						<button class="btn btn-info" type="button"
								data-ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							
							<button class="btn btn-primary" ng-click="exportPDF()" type="button">
										<i class="fa fa-file-excel-o"> </i> Export PDF
										<a	id="pdfReportDownload" stype="display:none"
											href="filePath/Pre_Plan_Calendar.pdf"
											download="Pre_Plan_Calendar.pdf"></a>
									</button> 
							
							</div>
					</div>
				</div>
     
     </div>

		<div class="panel-body padding-10">
			<div class="table-responsive" style="border: 1px solid #CCC;">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head" style="background-color:blue !important;">
					
						<tr>
							<th class="sorting width_2" st-sort="custCode">Created Date</th>
							<th class="sorting width_2" st-sort="custCode">Call Date</th>
							<th class="sorting width_2" st-sort="acctHead">Territory Code</th>
							<th class="sorting width_2" st-sort="custname">Customer</th>
							<th class="sorting width_3" st-sort="custshortname">New/Existing</th>
						    <th class="sorting width_3" st-sort="countryname">Customer Type</th>
							<th class="sorting width_3" st-sort="paymentcenter">Area-Location</th>
							<th class="sorting width_1" st-sort="activeStatus">Mode</th>
							<th class="sorting width_1" st-sort="activeStatus">Appointment/Walk in</th>
							<th class="sorting width_1" st-sort="activeStatus">Time Slot</th>
							<th class="sorting width_1">Action</th>
							<th class="sorting width_2">Sales Call Update</th> 
						</tr>
						
				    </thead>

               <tbody class="dataTables-Main-Body">

						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objItem in displayedCollection">							
							<td class="">{{objItem.createdDate}}</td>
							<td class="">{{objItem.meetDate}}</td>
							<td class="">{{objItem.territoryCodeDtl}}</td>
							<td class="">{{objItem.customerName}}</td>
							<td class="">{{objItem.customerType}}</td>
							<td class="">{{objItem.activity}}</td>
							<td class="">{{objItem.locationDtl}}</td>
							<td class="">{{objItem.mode}}</td>
							<td class="">{{objItem.appointment}}</td>
							<td class="">{{objItem.planTimeSlot}}</td>
							
						<td class="td-actions text-center">
					
						   <span class="edit-button  padding-right-5" data-ng-click="editRow(objItem.calCode,objItem.prePlanId)" 
						   data-toggle="tooltip" title="View Pre Plan">
						     <i class="fa  fa-eye fa-lg text-primary text" style="color:#23b7e5"></i> </span>
								
								
						  </td>
						  <td class="width_2" ng-if=" objItem.postplanstatus == true" >
									
								<button class="btn btn-danger" 
								type="button" 
								ng-click="updateCalen(objItem.postPlanId)">
								<!-- <i class="fa fa-save"> --></i> Update
							</button>

									
								</td>
								
								<td class="width_2" ng-if="objItem.postplanstatus == false" >
									
											<label style="color: Green; font-weight: 700;"> UPDATED </label>

										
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