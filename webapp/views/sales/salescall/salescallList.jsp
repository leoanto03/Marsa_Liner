<!-- <style>
.toggleBlock-currsor {
	cursor: pointer;
}

#otherBlock table>tbody>tr>td {
	padding: 2px !important;
}

.ngdialog-overlay {
	
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 72%;
	position: absolute;
	top: 20%;
	left: 14%;
	margin: 0 auto;
}

.bootstrap-datetimepicker-widget {
	z-index: 10000 !important;
}
</style> -->
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection"  st-persist="salesCallReportTable" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header1.jsp"%>

<!-- 		<style>
table {
	width: 100%;
	table-layout: fixed;
}

table td {
	word-wrap: break-word;
}
</style> -->
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form ">
				<%--  <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%> --%>
				<div class="panel-body">
					<form name="userLogForm" method="post" class="form-horizontal"
						novalidate>
						<div class="col-md-12 ">

                        <div class="col-md-3" ng-if="!RCFlag">
                          <div class="form-group">
                            <label class="col-md-5 control-label" style="padding-top: 7px;"> Region</label>
                               <div class="col-md-7">
                                 <selectivity list="regionlist" property="plancalen.region" id="region"
								  ng-model="territory.region" validation="required" name="region"
								  friendly-name="Region" disabled="TCFlag ||LCFlag || CCFlag  || ACFlag"></selectivity>
                             </div>
                         </div>
                      </div> 
                      
                       <div class="col-md-3" ng-if="RCFlag">
                          <div class="form-group">
                            <label class="col-md-5 control-label" style="padding-top: 7px;"> Region</label>
                               <div class="col-md-7">
                                 <selectivity list="regionlist" property="plancalen.region" id="region"
								  ng-model="territory.region" validation="required" name="region"
								  friendly-name="Region" ></selectivity>
                             </div>
                         </div>
                      </div> 


					  <div class="col-md-3">
                       <div class="form-group">
                         <label class="col-md-5 control-label" style="padding-top: 7px;"> Country</label>
                           <div class="col-md-7">
                               <selectivity list="countryList" property="plancalen.country"
								 id="country" ng-model="plancalen.country" data-toggle="tooltip" title="Please Enter Country"
								 name="country"  disabled="TCFlag ||LCFlag  || ACFlag"></selectivity>   
						    </div>
                         </div>
                     </div> 

					  <div class="col-md-3" ng-if="!ACFlag">
                        <div class="form-group">
                          <label class="col-md-5 control-label" style="padding-top: 7px;">Location</label>
                            <div class="col-md-7">
       		                  <selectivity list="portList" property="plancalen.location" id="location"
								ng-model="plancalen.location"  name="location"
								friendly-name="location" ></selectivity>
                             </div>
                           </div>
                        </div>
                        
                        <div class="col-md-3" ng-if="ACFlag">
                        <div class="form-group">
                          <label class="col-md-5 control-label" style="padding-top: 7px;">Location</label>
                            <div class="col-md-7">
       		                  <selectivity list="portList" property="plancalen.location" id="location"
								ng-model="plancalen.location"  name="location"
								friendly-name="location" disabled="LCFlag"></selectivity>
                             </div>
                           </div>
                        </div>
                     </div>

						<div class="col-md-12 ">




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

               <br>
               <br>
               <br>
               <br>
               <br>
					<!-- /row -->
					<div class="form-actions">
					   <div class="row">
						 <div class="col-md-12 ">
						    <button class="btn btn-success" type="button" class="btn btn-success"
								ng-click="getSearch()"><i class="fa fa-save"></i> Search</button>
							
						     <button class="btn btn-info" type="button"data-ng-click="reset()">
								<i class="fa fa-undo"></i> Reset</button>
						         
						       <%--  <security:authorize
									access="hasRole('${form_code}_${export}')">
						          <button class="btn btn-primary" ng-click="exportExcel()"> 
										<i class="fa fa-file-excel-o"> </i>Export to Excel <a
											id="salesId" stype="display:none"
											href="filePath/Sales Meet.xls"
											download="Sales Meet.xls"></a> 
									</button>
									</security:authorize> --%>
           					</div>
					     </div>
				      </div>
					</form>
				</div>
			</div>
			
			<div class="panel-body float-left padding-10" style="width: 100%;">
				<div class="table-responsive" style="border: 1px solid #CCC;">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
						<thead style="background-color: #e2e2e2;">
						 <tr>
							<th class="sorting width_10" st-sort="quotation">Sales Call Number</th>
							<th class="sorting width_25" st-sort="dataOfIssues">Customer</th>
							<th class="sorting width_10" st-sort="executive">Assign To</th>
							<th class="sorting width_10" st-sort="customer">Person Met</th>
							<th class="sorting width_10" st-sort="customer">Location</th>
							<th class="sorting width_10" st-sort="customer">Visit Date</th>
							<th class="sorting width_8" st-sort="createdBy">Created By</th>
							<th class="sorting width_8" st-sort="createdOn">Created On</th>
							<th class="sorting width_8" st-sort="updatedBy">Modified By</th>
							<th class="sorting width_8" st-sort="updatedOn">Modified On</th>
							<th class="sorting width_5 text-center">Action</th>
						 </tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="row in displayedCollection">

							<td class="sorting"><a ng-click="view(row.salescallAutoId)">
								<span tooltip="{{row.salescallAutoId}}"class="tool-tip-span font-blue">{{row.salescallAutoId}}</span></a></td>
							<td class="sorting">{{row.customer}}</td>
							<td class="sorting">{{row.executive}}</td>
							<td class="sorting">{{row.personMet}}</td>
							<td class="sorting">{{row.locationval}}</td>
							<td class="sorting">{{row.visitDate}}</td>
							<td class="sorting">{{row.createdBy}}</td>
							<td class="sorting">{{row.createdOn}}</td>
							<td class="sorting">{{row.updatedBy}}</td>
							<td class="sorting">{{row.updatedOn}}</td>
                            <td class=" td-actions text-center">
								 <span> <i class="fa fa-pencil text-success text"
									data-ng-click="editRow(row.salescallAutoId)"></i></span>
							
								<span><i class="fa fa-trash-o text-danger-dker text"
								  data-ng-click="deleteRow(row.salescallAutoId)"></i></span>
								<!-- <span > <i class="fa fa-envelope text-dark text"
					              	data-toggle="tooltip" title="Send Mail" data-ng-click="sendMail(row.salescallAutoId)"></i>
									</span> --></td>

							</tr>
						</tbody>

					</table>
				</div>
				<footer class="panel-footer panel-footer-list" style="padding: 0px;">
					<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
			</div>
			<!-- end widget content -->
		</div>

		<div id="printableTableId" class="col-md-12" style="display: none;">

			<div class="col-md-12">

				<div class="col-md-9" style="width: 55%; float: left;">
					<h4>Employee Report</h4>
				</div>
			</div>

			<div class="panel panel-default panel-default-list"
				style="width: 100%; float: left; padding-top: 10px;"
				st-table="displayedCollection1" st-safe-src="printRowCollection">

				<div class="panel-body float-left padding-0" style="width: 100%;">
					<div class="table-responsive ">
						<table
							class="table table-striped table-hover dataTable no-footer table-padding-cls"
							style="width: 100%; float: left;">
							<thead class="dataTables-Main-Head">
								<tr>
									<th class="sorting width_5" st-sort="weekNo">Week No</th>
								<th class="sorting width_10" st-sort="dateOfCall">Date of
									Call</th>
								<th class="sorting width_10" st-sort="customerType">Customer
									Type</th>
								<th class="sorting width_10" st-sort="customerName">Customer</th>
								<th class="sorting width_10" st-sort="port">PIC</th>
								<th class="sorting width_5" st-sort="teus">Annual Vol
									(TEUs)</th>
								<th class="sorting width_15" st-sort="objective">Prospects/Objective</th>
								<th class="sorting width_10" st-sort="salesCallDate">Sales
									Call Date</th>
								<th class="sorting width_10" st-sort="commodity">Commodity</th>
								<th class="sorting width_10" st-sort="conditions">Conditions
									for Support</th>
								<th class="sorting width_10" st-sort="support">Reason for
									Support</th>
								<th class="sorting width_10" st-sort="notSupport">Reason
									for not supporting</th>
								<th class="sorting width_10" st-sort="remarks">Remarks</th>
								</tr>
							</thead>
							<tbody class="dataTables-Main-Body">
								<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
									ng-repeat="item in displayedCollection">

									<td class="sorting" tooltip="{{item.weekNo}}">{{item.weekNo}}</td>
								<td class="sorting" title="{{item.dateOfCall}}">{{item.dateOfCall}}</td>
								<td class="sorting" title="{{item.customerType}}">{{item.customerType}}</td>
								<td class="sorting" title="{{item.customerName}}">{{item.customerName}}</td>
								<td class="sorting" title="{{item.port}}">{{item.port}}</td>
								<td class="sorting" title="{{item.teus}}">{{item.teus}}</td>
								<td class="sorting" title="{{item.objective}}">{{item.objective}}</td>
								<td class="sorting" title="{{item.salesCallDate}}">{{item.salesCallDate}}</td>
								<td class="sorting" title="{{item.commodity}}">{{item.commodity}}</td>
								<td class="sorting" title="{{item.conditions}}">{{item.conditions}}</td>
								<td class="sorting" title="{{item.support}}">{{item.support}}</td>
								<td class="sorting" title="{{item.notSupport}}">{{item.notSupport}}</td>
								<td class="sorting" title="{{item.remarks}}">{{item.remarks}}</td>

								</tr>
							</tbody>
						</table>
					</div>
				</div>
			</div>

		</div>



	</div>
</div>

<script type="text/ng-template" id="deliveryOrderpop"> 
<div class="model-header"></div>
					<legend>Container Status List</legend>


	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection1" st-safe-src="rowCollection1">
<div class="col-sm-12 col-md-12 col-lg-12 ">
						<div class="col-sm-4 col-md-4 col-lg-4 ">
							<div class="form-group">
								<label class="col-md-7 control-label"><b>Container No.</b></label><span style=" margin-left: -29px;">{{dummy}}</span>
							</div>
						</div>
                        <div class="col-sm-4 col-md-4 col-lg-4 ">
							<div class="form-group" >
								<label class="col-md-8 control-label"><b>Container Type :</b></label><span style=" margin-left: -32px;">{{dummy2}}</span>
							</div>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4 ">
							<div class="form-group">
								<label class="col-md-6 control-label"><b>On HireDate :</b></label><span style=" margin-left: -12px;">{{dummy1}}</span>
							</div>
						</div>
                          

					</div>
<div class="panel-body float-left padding-10" style="width: 100%;">
			 <div class="table-responsive" style=" border: 2px solid #CCC;">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
					<thead style="background-color: #e2e2e2;">
						<tr>
							
 							<th >Status</th>
                             <th >Status Definition</th>
 							<th >Status Date</th>
                            <th >Depot</th>
                             <th >Form Name</th>
							 <th >Pol</th>
 							<th >Pod</th>
							 <th >Vessel Name</th>
                            <th >Voyage Name</th>
                            <th >BL No.</th>

							</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="item in displayedCollection1">
	
						

							<td class="sorting" data-toggle="tooltip"
												title="{{item.cmsCode}}">{{item.cmsCode}}</td>
                               <td class="sorting" data-toggle="tooltip"
												title="{{item.status}}">{{item.status}}</td>
                              <td class="sorting" data-toggle="tooltip"
												title="{{item.statusDate}}">{{item.statusDate}}</td>
                               <td class="sorting" data-toggle="tooltip"
												title="{{item.depot}}">{{item.depot}}</td>
                               <td class="sorting" data-toggle="tooltip"
												title="{{item.formName}}">{{item.formName}}</td>

								  <td class="sorting" data-toggle="tooltip"
												title="{{item.pol}}">{{item.pol}}</td>
								  <td class="sorting" data-toggle="tooltip"
												title="{{item.pod}}">{{item.pod}}</td>
								  <td class="sorting" data-toggle="tooltip"
												title="{{item.vessel}}">{{item.vessel}}</td>
                                   <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.voyage}}</td>
                                   <td class="sorting" data-toggle="tooltip"
												title="{{item.blNo}}">{{item.blNo}}</td>
						
						</tr>
					</tbody> 

				</table>
			</div> 
<div class="model-footer" style="padding-left:45%;padding-top:8%">
			<button class="btn btn-danger" ng-click="closeUpload()">Cancel</button>
		</div>
		</div>
		</div>
	</div>

</div>



    </script>
