<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		 <%@include file="/views/layout/panel-header.jsp"%>
		 <input type="hidden" value="${form_code}" id="form_code_id">
		 <div class="row book-widget-row">
							<div class="col-md-12 col-lg-12 col-sm-12">
								<div class="form-group">
								
										<div class="col-sm-3 col-md-3 col-lg-3">
										<div class="form-group">
											<label class="col-md-5 control-label"
												style="text-align: right;">Service</label>
											<div class="col-md-5">
												 <selectivity list="serviceList"
													property="vesselUtil.sectorId"></selectivity>
											<!-- 	<select id="service_id"
        multiple="multiple"
        name="service"
        ng-model="vesselUtil.serviceli"
        ng-options="s as s.text for s in serviceList track by s.id">
</select> -->

											</div>
										</div>
									</div>
								
								<div class="col-sm-3 col-md-3 col-lg-3">
										<!-- <div class="form-group">
								<label class="col-md-5 control-label" style="text-align: right;">Vessel</label>
								<div class="col-md-5">
									<selectivity list="lVesselList" property="vesselUtil.vesselId"></selectivity>
								</div>
							</div> -->
										<div class="form-group">
											<label class="col-md-5 control-label"
												style="text-align: right;">Vessel<span
												style="color: red;"></span></label>
											<div class="col-md-5">
												<select id="ves_id" multiple="multiple" name="vessel"
													ng-model="vesselUtil.vesselli"
													ng-options="option.text for option in vesselList"
													data-dropdownmultiselect>
													<option data-ng-repeat="option in vesselList"
														value="{{getpolId(option)}}"
														data-ng-bind-template="{{option.vessel}}"></option>
												</select>
											</div>
										</div>
									</div>
								
							
									
								</div>
							</div>
						</div>

						<div class="form-actions">
							<div class="row">
								<div class="col-md-12 ">
									<!-- <button class="btn btn-primary" ng-click="getList(vesselUtil)">
										<i class="fa fa-search"> </i>View report
									</button> -->
									
								
								          <button class="btn btn-info" ng-if="vesselUtil.sectorId && vesselUtil.sectorId === 'IMR'" style=" background-color: #ec694a; border-color: #ec694a;" id="send_mail"  ng-click="sendMail();"  type="button">
										        <i class="fa fa-envelope"></i>
										        Publish & Send Mail
										      </button>
									
									<button class="btn btn-primary " id="excel_export" ng-click="exportData();"  type="button">
								        <i class="fa fa-save"></i>
								        Export Excel
								       </button>
								       <a id="tbPdfExport" stype="display:none" href="assets/excelDocument/scheduleVoyage.xls" download="scheduleVoyage.xls"></a>
            
            <a id="ediExport" stype="display:none" href="assets/edi/VesselScheduleEdi.txt" download="VesselScheduleEdi.txt"></a>
            <a id="ediYMLExport" style="display:none"  href="" download=""></a>
									<!-- <a id="excelExport" style="display: none"
										ng-href={{vesselUtil.filePath}} download={{vesselUtil.fileName}}></a> -->
									<button class="btn btn-info" type="reset"
										class="btn btn-primary" ng-click="formreset()">
										<i class="fa fa-undo"> </i>Reset
									</button>
									
									<button class="btn btn-success" type="button"
										data-ng-click="searchDtl(vesselUtil);">
										<i class="fa fa-search"></i> Search
									</button>
									
								</div>
							</div>
						</div>
						<br> <br>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting" st-sort="departureId">Vessel</th>
							<th class="sorting" st-sort="departureId">Voyage</th>
							<th class="sorting" st-sort="departureId">Service</th>
							<th class="sorting text-center" st-sort="departureId">Vessel Type</th>
							<th class="sorting" st-sort="vesselName">Sch Start Date</th>
							<th class="sorting" st-sort="vesselName">Sch End Date</th>
							<th class="sorting" st-sort="vesselName">Status</th>
							<th class="sorting" st-sort="vesselName">Status Date</th>
							<th class="text-center">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="scheduleVoyage in displayedCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>
							<td class="">{{scheduleVoyage.vesselName}}</td>
							<td class="">{{scheduleVoyage.voyageId}}</td>
							<td class="">{{scheduleVoyage.serviceCode}}</td>
							<td class="text-center">{{getVesselTypeName(scheduleVoyage.vesselType) }}</td>
							<td class="sorting ">{{scheduleVoyage.schStartDate}}</td>
							<td class="sorting ">{{scheduleVoyage.schEndDate}}</td>
							<td class="sorting ">{{scheduleVoyage.voyageStatus}}</td>
							<td class="sorting ">{{scheduleVoyage.dateOfStatus}}</td>
							<td class=" td-actions text-center">
							<security:authorize access="hasRole('${form_code}_${modify}')">
							<span> <i
									class="fa  fa-pencil text-success text"
									data-ng-click="editVoyage(scheduleVoyage)"></i>
							</span>
							 </security:authorize>
							 <security:authorize access="hasRole('${form_code}_${print}')">
							 <a id="ediTRNExport{{scheduleVoyage.voyageId}}" style="display:none"  href="" download=""></a>
							<span> <i title="EDI"
										style="cursor: pointer;"
										data-ng-click="sendTRNEDI(scheduleVoyage.voyageId)"
									class="fa fa-file text" ></i>
							</span> 
							 </security:authorize>
							<security:authorize access="hasRole('${form_code}_${delete}')">
							<span> <i class="fa fa-trash-o text-danger-dker text"
									data-ng-click="deleteWholeVoyage(scheduleVoyage,$index)"></i>
							</span>
							</security:authorize>
							<span> <i
									class="fa   fa-eye text-success text"
									data-ng-click="viewVoyage(scheduleVoyage)"></i>
							</span>
							<security:authorize access="hasRole('${form_code}_${loc_flag}')">
							<span> <i class="fa fa-refresh text-success"
									style="color: blue;" title="SyncVoyage" aria-hidden="true"
									data-ng-click="syncVoyage(scheduleVoyage.voyageId, $index)"></i>
							</span>
							</security:authorize>
							</td>
							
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
</div>

<script type="text/ng-template" id="myModalContent">
<div class="modal-header mail-header h4">Send Mail To The Customer</div>

<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="employeeList">
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox"
                           ng-model="selectAll"
                           ng-change="toggleSelectAll(selectAll)"> <i></i>
							</label></th>
            				<th class="width_30 text-center">Email Id</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objEmployeeList in displayedCollection track by $index" class="mlo_slot_mapping_cls">
            <td class="width_1">
             <label class="i-checks m-b-none">
              <input type="checkbox" name="post[]" ng-model="objEmployeeList.checked"  ng-change="onRowSelectionChange()" class="bulk-delete">
              <i></i>
             </label>
            </td>
            <td class="width_30 text-center">
            	<input type="text" ng-model="objEmployeeList.emailId" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
 
            </td>
           </tr>
            </tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
<div class="modal-footer">
	<button class="btn btn-success m-t-sm" ng-click="mailConform(objEmployeeList)">OK</button>
	<button class="btn btn-danger m-t-sm" ng-click="closeThisDialog()">Cancel</button>
</div>
	</div>

 </script>
 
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
  <a href="assets/docs/Schedule_Voyage_Blank.xls" class="control-label">Download sample excel file</a>
   <button class="btn btn-info" type="button" ng-click="uploadBookingRequest('U')">Upload</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>
<style>