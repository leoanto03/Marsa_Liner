
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
	 <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb in line-block padding-left-10">
    <li>
     <a>Operations</a>
    </li>
    <li>
   <a>Transhipment</a>
    </li>
    <li>
     <a>Yard Audit Inventory Upload</a>
    </li>
   </ol>
  </div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="tscondetaForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-6 col-lg-6">
						<fieldset>							 
								<div class="form-group">
								<label class="col-md-5 control-label">DIS - VOYAGE</label>
								<div class="col-md-7">								
										<input type="text" class="form-control input-sm"
										name="dischargeVesselid" id="dischargeVesselid"
										ng-model="translo.voyage_No" />								
								</div>
							</div>
							
								<div class="form-group">
								<label class="col-md-5 control-label">DIS - Rotation</label>
								<div class="col-md-7">								
										<input type="text" class="form-control input-sm"
										name="dischargerotation" id="dischargerotation"
										ng-model="translo.discharge_Rotation" />								
								</div>
							</div>
							
							 	 
							
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-6 col-lg-6">
						<fieldset>
						 
							
							<div class="form-group">
								<label class="col-md-5 control-label">CONN - VOYAGE</label>
								<div class="col-md-7">								
										<input type="text" class="form-control input-sm"
										name="connvoyageid" id="connvoyageid"
										ng-model="translo.load_Voyage_No" />								
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">CONN - ROTATION</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="connrotation" id="connrotation"
										ng-model="translo.load_Rotation" />

								</div>
							</div>
								 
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
										
											<button class="btn btn-danger" type="button"
											ng-click="resetData()">
											<i class="fa fa-refersh"></i> Reset
										</button>
										  <security:authorize access="hasRole('${form_code}_${upload}')"> 
											<button class="btn btn-success" type="button"
												ng-click="fileNewUpload()">Upload</button>
										  </security:authorize> 
										
									 
									<security:authorize access="hasRole('${form_code}_${export}')">
										<button class="btn btn-success" type="button"
											ng-click="pendingExcelfile()">
											<i class="fa fa-excel"></i> DISCREPANCY  LIST
										</button>
									</security:authorize>
 

								 
								 	<security:authorize access="hasRole('${form_code}_${export}')"> 
										<button class="btn btn-info" type="button"
											ng-click="matchingExcelfile()">
											<i class="fa fa-excel"></i> MATCHING LIST
										</button>
								  </security:authorize>  
								 <%--  	<security:authorize access="hasRole('${form_code}_${export}')"> 
										<button class="btn btn-success" type="button"
											ng-click="pendingExcelfile()">
											<i class="fa fa-excel"></i> DISCREPANCY  LIST
										</button>
									  </security:authorize>   --%>
									 	<security:authorize access="hasRole('${form_code}_${export}')"> 
										<button class="btn btn-primary" type="button"
											ng-click="exportExcelfile()">
											<i class="fa fa-excel"></i> YAI Report
										</button>
								 	</security:authorize> 
									

									<div class="test"></div>
								<div class="excel"></div>	
										<a id="tbnewExport" style="display: none"
											href="filePath/Yard_Audit_Inventory_Upload.xlsx"
											download="Yard_Audit_Inventory_Upload.xlsx"></a>

									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>
	<div ng-if="messageHeaderList.length > 0">
				<div>
					<header id="btntoggle" data-role="heading"
						class="btn btn-default col-sm-12 col-md-12 col-lg-12"
						data-ng-click="isCollapsed = !isCollapsed">
						<div class="row">
							<a>Report Header</a>
						</div>
					</header>
					<div data-role="content" class="form-horizontal"
						data-collapse="isCollapsed">
						<ul class="dragList row list-unstyled">
							<li data-ng-repeat="column in messageHeaderList"
								class="col-sm-3 col-md-3 col-lg-3">
								<div class="row" data-ng-drag="column.isDraggable"
									data-ng-drop="column.isDraggable"
									data-ng-drop-success="onDropComplete($index, $data,$event)"
									data-ng-drag-data="column" style="width: 100%">
									<label class="control-label col-md-8">{{column.title}}
										:</label>
									<div class="col-md-4">
										<label class="i-checks m-b-none checkbox"> <input
											type="checkbox" data-ng-click="getSelectedColumn(column)"
											data-ng-model="column.visible"
											data-ng-disabled="column.isDefault" /> <i></i>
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
					</div>
				</div>
			</div>



			<div class="wrapper-md">
				<div class="panel panel-default panel-default-form">
					<div class="panel-heading panel-heading-form font-bold">
						<ol class="breadcrumb padding-left-0">
							<li><a></a></li>
						</ol>
					</div>
					<div class="panel-body " st-table="displayedCollection"
						st-safe-src="rowCollection">
						<%@include file="/views/layout/panel-header.jsp"%>
						<div class="table-responsive ">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
									<th class="width_7 text-center"></th>
										<th  
											data-ng-repeat="column in messageHeaderList "
											
											rowspan={{column.rowspan}} colspan={{column.colspan}} data-ng-class={hide:(!column.visible)}>
											<span ng-show ="column.id!='exp_arrive_date'" class="width_7 text-center">{{column.title}}</span>
											<span ng-show ="column.id=='exp_arrive_date'" class="width_12 text-center">{{column.title}}</span>
											</th>
											
									</tr>

								</thead>
								<tbody ng-repeat="(trindex,objTranslationItem) in displayedCollection"
									ng-if="displayedCollection.length>0">
									<tr>
									 
										
										<td class="" > <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]" data-ng-model="objTranslationItem.select">
         <i></i>
        </label ></td>
										
										<td ng-repeat="column in messageHeaderList" ng-switch
											on="column.title" rowspan={{column.rowspan}}
											colspan={{column.colspan}}
											data-ng-class={hide:(!column.visible)}  >
											<span  >
											{{objTranslationItem[column.id]}}
											</span>
											 
											
											</td>
											
											 
											
										 
											
									</tr>
								</tbody>
							</table>
						</div>
						<footer class="panel-footer">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
					</div>
				</div>
			</div>
 <br><br>
     
	</div>
</div>
 

<script type="text/ng-template" id="fileNewModal">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
   <input type="file" class="form-control btn-primary" name="excelfile"
          onchange="angular.element(this).scope().uploadFile(this)" accept=".xlsx,.xls" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
	<a ng-click="downloadNewFile()">Download sample excel file</a>
  
   <button class="btn btn-info" type="button" ng-click="uploadFileUpload()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script> 