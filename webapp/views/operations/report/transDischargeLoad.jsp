<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
<p style="color: #FF4500;font-weight: 400;" onmouseover="this.stop();" onmouseout="this.start();"  scrolldelay="100" 
  >Please Note:- <i style="color: #0000FF">New stack code <span style="color :#0C690C">MARSALINER, TASS / TGX(only for these ports - KWSWK,SADMM,BHBAH,ADANI,IMICT,IJNPT,GTI,NSIGT,NSICT,BMCT,ICT,UQR,BMT,IQBGT,IQSJ,INHZA)</span> will accept for all <span style="color :#0C690C">TBL/STACK USAGE /CYFO /FICY</span>. W.E.F <span style="color :#0C690C">1st FEB</span> system won't allow any user to upload TBL file with old STACK CODE <span style="color :#0C690C">(KCA,TASS,VERESK& PRMOC)</span>.</i> </p>		
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="tscondetaForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-6 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">VESSEL</label>
								<div class="col-md-7">
								
								 
									<selectivity list="vesselList" property="translo.vessel_name"
										id="vessel_id" ng-model="translo.vessel_name" name="vessel_id"></selectivity>
										</div>
										
								</div>
							
								<div class="form-group">
								<label class="col-md-5 control-label">Third Party-VESSEL</label>
								<div class="col-md-7">								
										<input type="text" class="form-control input-sm"
										name="tvesselid" id="tvesselid"
										ng-model="translo.tvessel_name" />								
								</div>
							</div>
							
							<div class="form-group ">
								<label class="col-md-5 control-label">CONTAINER NO</label>
								<div class="col-md-7 ">

									<input type="text" class="form-control input-sm"
										name="containerNo" id="containerNo"
										ng-model="translo.containerNo" />
								</div>
							</div>
								<div class="form-group">
								<label class="col-md-5 control-label">ORIGIN PORT</label>
								<div class="col-md-7">
								
								 
									<selectivity list="portList" property="translo.origin_port"
										id="originport_id" ng-model="translo.origin_port" name="originport_id"></selectivity>
										</div>
										
								</div>
									<div class="form-group">
								<label class="col-md-5 control-label">TSDL FROM DATE</label>
								<div class="col-md-7">
								
								 
									<ng-bs3-datepicker data-ng-model="translo.tsdlfromdate" date-format="DD/MM/YYYY"  />
										</div>
										
								</div>
								
								<div class="form-group">
								<label class="col-md-5 control-label">LINE CODE</label>
								<div class="col-md-7">
								
								 
									<selectivity list="stackList" property="translo.stack"
										id="stack" ng-model="translo.stack" name="stack"></selectivity>
										</div>
										
								</div> 
								
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-6 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">VOYAGE</label>
								<div class="col-md-7">
									<selectivity list="voyageList"
										property="translo.agent_voyage_number" id="voyage_id"
										ng-model="translo.agent_voyage_number" name="voyage_id"></selectivity>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Third Party-VOYAGE</label>
								<div class="col-md-7">								
										<input type="text" class="form-control input-sm"
										name="tvoyageid" id="tvoyageid"
										ng-model="translo.tagent_voyage_number" />								
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">ROTATION NUMBER</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="rotation" id="rotation"
										ng-model="translo.rotation_number" />

								</div>
							</div>
									<div class="form-group">
								<label class="col-md-5 control-label">DESTINATION PORT</label>
								<div class="col-md-7">
								
								 
									<selectivity list="portList" property="translo.distination_port"
										id="detinationport_id" ng-model="translo.distination_port" name="detinationport_id"></selectivity>
										</div>
										
								</div>
								
								<div class="form-group">
								<label class="col-md-5 control-label">TSDL TO DATE</label>
								<div class="col-md-7">
								
								 
									<ng-bs3-datepicker data-ng-model="translo.tsdltodate" date-format="DD/MM/YYYY"  />
										</div>
										
								</div>
								
							<!-- <div class="form-group">
								<label class="col-md-5 control-label">STACK</label>
								<div class="col-md-7">
								
								 
									<selectivity list="stackList" property="translo.stack"
										id="stack" ng-model="translo.stack" name="stack"></selectivity>
										</div>
										
								</div> -->
																
						</fieldset>
					</div>

				</div>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button"
											ng-click="getData()">
											<i class="fa fa-search"></i> Search
										</button>
										
											<button class="btn btn-success" type="button"
											ng-click="resetData()">
											<i class="fa fa-refersh"></i> Reset
										</button>
										<security:authorize access="hasRole('${form_code}_${upload}')">
											<button class="btn btn-success" type="button" id ="uploadfile"
												ng-click="fileNewUpload()">Upload</button>
										</security:authorize>

										<%--     <security:authorize access="hasRole('${form_code}_${export}')">
        <button  class="btn btn-success"
                                        id="exportXl"   data-ng-click="excel();"
                                        type="button">
                                        <i class="fa fa-print"></i> Export Excel
                                        </button>
  </security:authorize>
                            --%>

										<security:authorize access="hasRole('${form_code}_${delete}')">
											<button class="btn btn-info" 
												data-ng-click="bulkDelete();" type="button">
												<i class="fa fa-trash"></i> Bulk Delete
											</button>
										</security:authorize>
										
										<security:authorize access="hasRole('${form_code}_${export}')">
										<button class="btn btn-primary" type="button"
											ng-click="exportTblExcelfile()">
											<i class="fa fa-excel"></i> Discharge Summary EXCEL
										</button>
									</security:authorize>
										<security:authorize access="hasRole('${form_code}_${export}')">
										<button class="btn btn-primary" type="button"
											ng-click="exportExcelfile()">
											<i class="fa fa-excel"></i> TSDL Report
										</button>
									</security:authorize>
									
									

									<div class="test"></div>
									
										<a id="tbnewExport" style="display: none"
											href="filePath/TS_Discharge_Load.xlsx"
											download="TS_Discharge_Load.xlsx"></a>

									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>
		<div class="dynamic-table m-t-sm"
			data-ng-if="messageHeaderList.length > 0">
			<header id="btntoggle" data-role="heading"
				class="btn btn-default col-sm-12 col-md-12 col-lg-12"
				data-ng-click="isCollapsed = !isCollapsed">
				<div class="row">
					<a>Report Header</a>
				</div>
			</header>
			<div data-role="content" class="form-horizontal panel"
				data-collapse="isCollapsed">
				<ul class="dragList row list-unstyled">
					<li data-ng-repeat="column in messageHeaderList"
						data-ng-drop="true"
						data-ng-drop-success="onDropComplete($index, $data,$event)"
						class="col-sm-3 col-md-3 col-lg-3">
						<div class="row" data-ng-drag="true" data-ng-drag-data="column">
							<label class="control-label col-md-8">{{column.title}} :</label>
							<div class="col-md-4">
								<label class="i-checks m-b-none checkbox"> <input
									type="checkbox" data-ng-click="getSelectedColumn(column)"
									data-ng-model="column.visible"
									data-ng-disabled="column.isDefault" /><i></i>
								</label>
							</div>
						</div>
					</li>
					<li class="col-md-3 col-sm-3 col-lg-3 last-child"
						data-ng-drop="true"
						data-ng-drop-success="onDropComplete($index, $data,$event)">
						<div class="row">
							<div class="col-md-4">
								<label class="i-checks m-b-none checkbox"> </label>
							</div>
						</div>
					</li>
				</ul>
				<a id="slotExport" stype="display:none"
					href="filePath/Ts-SlotMessage.xlsx" download="Ts-SlotMessage.xlsx"></a>

			</div>
			<div class="table-responsive col-sm-12 col-md-12 col-lg-12 m-t-sm"
				st-table="displayedCollection" st-safe-src="transDisLoad"
				data-ng-if="columnHeader.length > 0 ">

				<table
					class="table table-striped b-t b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th><label class="i-checks m-b-none"> <input
									type="checkbox" ng-model="selectedAll"
									ng-change="checkSlotMsgAll(transDisLoad,selectedAll)">
									<i></i>
							</label>
							<th class="sorting" data-st-sort="column.id"
								data-ng-repeat="column in columnHeader"
								data-ng-class={hide:(!column.visible)}><span>{{column.title}}</span>

							</th>
						</tr>
					</thead>
					<tbody>
						<tr ng-repeat="slot in displayedCollection"
							ng-if="displayedCollection.length>0">
							<td><label class="i-checks m-b-none"> <input
									type="checkbox" ng-model="slot.select"
									ng-change="checkSlotMsg(slot.select,selectedAll)"> <i></i>
							</label></td>
							<td ng-repeat="column in columnHeader"
								data-ng-class={hide:(!column.visible)}><span>{{slot[column.id]}}</span>

							</td>
						</tr>
					</tbody>
				</table>
   
				<footer class="panel-footer">
						<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
			</div>
		</div>
 <br><br>
     <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <span class="padding-left-10">
       <a class="btn btn-success btn-sm" data-ng-click="helpVideo()"> Transhipment Loading Help </a>
      </span>
     </div>
    </div>
	</div>
</div>
</div>
</div>

<script type="text/ng-template" id="fileNewModal">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
	<a ng-click="downloadNewFile()">Download sample excel file</a>
  
   <button class="btn btn-info" type="button" ng-click="uploadnewSlotMessage()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>
 
 <script type="text/ng-template" id="TransDischargeHelpModal">
<div class="modal-header"> Trans Module Help </div>
<div class="row">
<div class="width_95 m-n-auto">
 <iframe title='YouTube video player' class='booking-request-video-player' type='text/html'
        width='1024' height='768' src='feederhelpvideos/Transhipment_Module.mp4'
        type='application/x-shockwave-flash' allowscriptaccess='always' allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
 <button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>

 </script>