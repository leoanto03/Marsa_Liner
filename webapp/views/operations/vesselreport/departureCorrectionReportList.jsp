<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
	<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body form-horizontal">
			<div class="row book-widget-row">
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Vessel </label>
							<div class="col-md-6 inputGroupContainer">
								<selectivity list="vesselList" property="departureReport.vesselCode" id="vessel_id" object="vesselObj"></selectivity>
					        <!-- <select ng-model="departureReport.vesselCode"
    id="vessel_id"
    name="berthId"
    allow-single-deselect="true"
    chosen
    search_contains="true"
    ng-options="r.id as r.text for r in vesselList" style="width: 200px;">
    </select> -->
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Voyage</label>
							<div class="col-md-7">
								<selectivity list="voyageList" property="departureReport.voyageId" id="voyage_id"></selectivity>
        <!-- <select ng-model="departureReport.voyageId"
    id="voyage_id"
    allow-single-deselect="true"
    chosen
    search_contains="true"
    ng-options="r.id as r.text for r in voyageList" style="width: 200px;">
    </select> -->
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Port</label>
							<div class="col-md-6 inputGroupContainer">
								<selectivity list="portList" property="departureReport.port" id="port_id"></selectivity>
       <!--   <select ng-model="departureReport.port"
    id="port_id"
    allow-single-deselect="true"
    chosen
    search_contains="true"
    ng-options="r.id as r.text for r in portList" style="width: 200px;">
    </select> -->
							</div>
						</div>
					</fieldset>
				</div>



			</div>
			
			<div class="row book-widget-row">
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label">Correction Code</label>
										<div class="col-md-6 inputGroupContainer">
											<input type="text" data-ng-model="departureReport.departureIdCR"
									class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label">From
											Date </label>
										<div class="col-md-7">
											<ng-bs3-datepicker data-ng-model="departureReport.fromDate"
												date-format="DD/MM/YYYY"  />
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label">To
											Date </label>
										<div class="col-md-6 inputGroupContainer">
											<ng-bs3-datepicker data-ng-model="departureReport.toDate"
												date-format="DD/MM/YYYY" />
										</div>
									</div>
								</fieldset>
							</div>
						</div>
			 <div align="center" class="form-actions">
				<div class="row text-center">
					<div class="col-md-12 ">
					
		<!--		<div class="col-md-1">
		
			<span class ="padding-left-10">
		 		<a class="btn btn-success btn-sm" data-ng-click="helpVideo('Departure_Report','Vessel Departure Report Help')">Help video</a>	         	
		    </span>
		   
	    </div>
 -->
					<%--  <security:authorize access="hasRole('${form_code}_${view}')">
						<button class="btn btn-success" type="button"
							data-ng-click="getDepartureReportCR();">
							<i class="fa fa-search"></i> Correction Request
						</button>
						</security:authorize> --%>
					  <security:authorize access="hasRole('${form_code}_${view}')">
						<button class="btn btn-success" type="button"
							data-ng-click="getDepartureReportList();">
							<i class="fa fa-search"></i> Search
						</button>
						</security:authorize>
						<%-- <security:authorize access="hasRole('${form_code}_${upload}')">
						
						<button class="btn btn-danger" type="button" style=" background-color: blueviolet; border-color: blueviolet;" ng-click="fileUpload()">
				        Upload
				       </button></security:authorize> --%>
						<button data-ng-click="resetTdrMlo();" type="button"
							class="btn btn-info" tooltip="Reset">
							<i class="fa fa-undo"></i> Reset
						</button>
					</div>
				</div>
			</div>
		</div>
	</div>
	
	
	<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
	  <div class="panel-heading panel-heading-list  font-bold">
  
   <%@include file="/views/layout/panel-header.jsp"%>
  </div>
<div class="panel-body float-left padding-0">
  <div class="table-responsive ">
 <table class="table table-striped table-hover dataTable no-footer">
	     <thead class="dataTables-Main-Head">
	     
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting" st-sort="departureIdCR">Correction Id</th>
							<th class="sorting" st-sort="departureId">Departure Id</th>
							<th class="sorting" st-sort="vesselName">Vessel Name</th>
							<th class="sorting" st-sort="voyageId">Voyage</th>
							<th class="sorting" st-sort="portCode">Port Name</th>
							<th class="sorting" st-sort="portSeq">Port-Sequence</th>
							<th class="sorting" st-sort="vesselReadyForSail">Vessel
								Ready for sailing</th>
							<th class="sorting" st-sort="vesselUnberthed">Vessel
								Unberthed</th>
							<!-- <th class="text-center">Action</th> -->
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
					
					
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="departureReport in displayedCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>
							<td><a ng-click="view(departureReport.departureIdCR)">
							             <span tooltip="{{departureReport.departureIdCR}}" class="tool-tip-span font-blue">{{departureReport.departureIdCR}}</span>
							         </a>
					       </td>
							 <td class="">{{departureReport.departureId}}</td> 
							<td class="sorting ">{{departureReport.vesselName}}</td>
							<td class="sorting ">{{departureReport.voyageId}}</td>
							<td class="sorting ">{{departureReport.portCode}}</td>
							<td class="sorting">{{departureReport.portSeq}}</td>
							<td class="sorting">{{departureReport.vesselReadyForSail}}</td>
							<td class="sorting">{{departureReport.vesselUnberthed}}</td>
							<%-- <td class=" td-actions text-center">
							  <security:authorize access="hasRole('${form_code}_${modify}')">
							<span> <i
									class="fa  fa-pencil text-success text"
									data-ng-click="editRow(departureReport.departureId, departureReport.eStatus)"></i>
							</span> 
							</security:authorize>
							  <security:authorize access="hasRole('${form_code}_${delete}')">
							<span> <i class="fa fa-trash-o text-danger-dker text"
									data-ng-click="deleteRow(departureReport.departureId,$index, departureReport.eStatus)"></i>
							</span>
							</security:authorize>
							 <security:authorize access="hasRole('${form_code}_${correction_approve}')"> 
							<button class="btn btn-success" type="button"  ng-if = "departureReport.estimatestatus == 'A'"
							data-ng-click="getDepartureReportCR(departureReport.departureId);">
							<i></i> CR
						</button>
						 </security:authorize> 
							</td> --%>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>

<script type="text/ng-template" id="fileModal">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
   <a href="assets/docs/Departure_Report_Sample.xls" class="control-label">Download sample excel file</a>
   <button class="btn btn-info" type="button" ng-click="uploadDepartureReport()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>