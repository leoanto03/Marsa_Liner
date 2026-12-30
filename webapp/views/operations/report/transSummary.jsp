<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="transSummaryForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">DIS-VESSEL</label>
								<div class="col-md-7">
									<selectivity list="vesselList" property="translo.vessel"
										id="vessel_id" ng-model="translo.vessel" name="vessel_id"
										friendly-name="VESSEL" form-name="transSummaryForm"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Third Party DIS-VESSEL</label>
								<div class="col-md-7">
									
												<input type="text" class="form-control input-sm"
										name="tvessel_id" id="tvessel_id"
										ng-model="translo.tvessel" />	
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">LOAD-VESSEL</label>
								<div class="col-md-7">
								
									
									<selectivity list="vesselList" property="translo.crvessel"
										id="vessel_id" ng-model="translo.crvessel" name="vessel_id"
										friendly-name="VESSEL" form-name="tscondetaForm"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Third Party LOAD-VESSEL</label>
								<div class="col-md-7">
									
												<input type="text" class="form-control input-sm"
										name="lvessel_id" id="lvessel_id"
										ng-model="translo.lvessel" />	
								</div>
							</div>
						
							<div class="form-group ">
								<label class="col-md-5 control-label">Shipment Terms</label>
								<div class="col-md-7">
									<select ng-model="shipmentterms" multiple="multiple"
										id="shipmentterms_id" name="shipmentterms_id"
										ng-options="option for option in shipTermsList">
									</select>


								</div>
							</div>
<div class="form-group">
								<label class="col-md-5 control-label">Discharge Rotation No</label>
								<div class="col-md-7">
								<input type="text" class="form-control input-sm"
										name="rotation_id" id="rotation_id"
										ng-model="translo.rotation" />		
									
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Line Code</label>
								<div class="col-md-7">
									<selectivity list="lineCodeList" property="translo.linecode"
										id="linecode_id" ng-model="translo.linecode"
										name="linecode_id" friendly-name="linecode"
										form-name="tscondetaForm"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">DIS-VOYAGE</label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="translo.voyage"
										id="voyage_id" ng-model="translo.voyage" name="voyage_id"
										friendly-name="VOYAGE" form-name="transSummaryForm"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Third Party DIS-VOYAGE</label>
								<div class="col-md-7">
								<input type="text" class="form-control input-sm"
										name="tvoyage_id" id="tvoyage_id"
										ng-model="translo.tvoyage" />		
									
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">LOAD-VOYAGE</label>
								<div class="col-md-7">
									<selectivity list="crvoyageList" property="translo.crvoyage"
										id="crvoyage_id" ng-model="translo.crvoyage" name="voyage_id"
										friendly-name="VOYAGE" form-name="transSummaryForm"></selectivity>
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-5 control-label">Third Party LOAD-VOYAGE</label>
								<div class="col-md-7">
									
												<input type="text" class="form-control input-sm"
										name="lvoyage_id" id="lvoyage_id"
										ng-model="translo.lvoyage" />	
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">Container No</label>
								<div class="col-md-7">

									<input type="text" ng-model="translo.containerNo"
										class="form-control input-sm">

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Load Rotation No</label>
								<div class="col-md-7">
								<input type="text" class="form-control input-sm"
										name="loadrotation_id" id="loadrotation_id"
										ng-model="translo.loadrotation" />		
									
								</div>
							</div>
							
														<center>
							<div class="form-group">
								<label class="col-md-5 control-label">Port Invoice No</label>
								<div class="col-md-7">
									
												<input type="text" class="form-control input-sm"
										name="rotation" id="rotation"
										ng-model="translo.rotation" placeholder="Please type the Port Invoice No or Rotation No"/>
										
									<button class="btn btn-primary" type="button"
											data-ng-click="exportPortInvoice()">
											<span class="fa fa-file-excel-o"></span> Download Discrepancy Report
											<a id="containerExport" stype="display:none"
												href="filePath/PortInvoice.xlsx"
												download="PortInvoice.xlsx"></a>
										</button>	
									
								</div>																												
							</div>
							</center>
						
						
							
						
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-7">
									<!-- <selectivity list="porthdrList" property="translo.pol" id="pol_id"
										ng-model="translo.pol" name="pol_id" friendly-name="PORT"
										form-name="transSummaryForm"></selectivity>
									 -->	
										<select ng-model="pol" multiple="multiple"
										id="pol_id" name="pol_id"
										ng-options="option for option in porthdrList">
									</select>
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-7">
									<select ng-model="pod" multiple="multiple"
										id="pod_id" name="pod_id"
										ng-options="option for option in porthdrList">
									</select>
									<!-- <selectivity list="porthdrList" property="translo.pod" id="pod_id"
										ng-model="translo.pod" name="pod_id" friendly-name="PORT"
										form-name="transSummaryForm"></selectivity> -->
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">POT</label>
								<div class="col-md-7">
									<selectivity list="porthdrList" property="translo.port"
										id="port_id" ng-model="translo.port" name="port_id"
										friendly-name="PORT" form-name="tscondetaForm"></selectivity>
								</div>
							</div>
								<div class="form-group">
								<label class="col-md-5 control-label">NO OF INSTALMENT</label>
								<div class="col-md-7">
									
												<input type="text" class="form-control input-sm"
										name="noofinstalment_id" id="noofinstalment_id"
										ng-model="translo.noofinstalment" />	
								</div>
							</div>
							
						<div class="form-group ">
								<label class="col-md-5 control-label">Output Based on </label>
								<div class="col-md-7">
									<selectivity list="typeOfFile" property="translo.typeoffile"
										id="typeoffile_id" ng-model="translo.typeoffile"
										name="typeoffile_id" friendly-name="typeoffile"
										form-name="transSummaryForm"></selectivity>

								</div>
							</div>
	<div class="form-group ">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
							 
										<!-- <selectivity list="customerList" property="translo.customer"
										id="customer_id" ng-model="translo.customer" name="customer_id"
										friendly-name="CUSTOMER" form-name="transSummaryForm"></selectivity>
										 -->
											<select ng-model="customer" multiple="multiple"
										id="customer_id" name="customer_id"
										ng-options="option.id as option.text for option in customerList">
									</select>
									
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Stack Usage Id</label>
								<div class="col-md-7">
									<selectivity list="stackusageidlist" property="translo.stackusageidlist"
										id="stackusage_id" ng-model="translo.stackusageidlist" name="stackusage_id"
										friendly-name="STACK USAGE ID" form-name="transSummaryForm"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
			</form>
		</div>
		<div class="">
			<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-12">
					<div class="content">
						<div class="form-actions">
							<div class="row">
								<div class="col-md-12">
								<%-- 	<security:authorize access="hasRole('${form_code}_${search}')">
										<button class="btn btn-primary" type="button"
											ng-click="tdrsummary()">
											<i class="fa fa-search"></i> TDR Summary
										</button>
									</security:authorize> --%>
									<security:authorize access="hasRole('${form_code}_${search}')">
										<button class="btn btn-success" type="button"
											ng-click="submit() ;isCollapsed=true">
											<i class="fa fa-search"></i> Search
										</button>
									</security:authorize>

									<button class="btn btn-info" type="button" ng-click="reset()">
										<i class="fa fa-undo"></i> Reset
									</button>
									<security:authorize access="hasRole('${form_code}_${export}')">
										<button class="btn btn-success" type="button"
											ng-click="pendingallocation() ;isCollapsed=true">
											<i class="fa fa-excel"></i> Pending Allocation
										</button>
									</security:authorize>
									<security:authorize access="hasRole('${form_code}_${export}')">
										<button class="btn btn-success" type="button"
											ng-click="exportTxt()">
											<i class="fa fa-excel"></i>Manifest File
										</button>
									</security:authorize>
									<security:authorize access="hasRole('${form_code}_${export}')">
										<button class="btn btn-info" type="button"
											ng-click="exportCSV()">
											<i class="fa fa-excel"></i> Discharge List CSV
										</button>
									</security:authorize>
									<security:authorize access="hasRole('${form_code}_${export}')">
										<button class="btn btn-info" type="button"
											ng-click="exportLoadlistCSV()">
											<i class="fa fa-excel"></i> Load List CSV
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
											ng-click="exportloadExcelfile()">
											<i class="fa fa-excel"></i> Load Summary EXCEL
										</button>
									</security:authorize>
									
									<security:authorize access="hasRole('${form_code}_${export}')">
										<button class="btn btn-primary" type="button"
											ng-click="exportdischargeData()">
											<i class="fa fa-excel"></i> TSDL Report
										</button>
									</security:authorize><br><br>
									<security:authorize access="hasRole('${form_code}_${export}')">
										<button class="btn btn-info" type="button"
											ng-click="traceDischargeFiling()">
											<i class="fa fa-excel"></i> Trace Discharge Filing
										</button>
									</security:authorize>
									
									<security:authorize access="hasRole('${form_code}_${export}')">
										<button class="btn btn-info" type="button"
											ng-click="traceLoadFiling()">
											<i class="fa fa-excel"></i> Trace Load Filing
										</button>
									</security:authorize>
										<security:authorize access="hasRole('${form_code}_${export}')">
										<button class="btn btn-info" type="button"
											ng-click="trackexportTxt()">
											<i class="fa fa-excel"></i> Trace Manifest File
										</button>
									</security:authorize>
									
									
										<security:authorize access="hasRole('${form_code}_${modify}')">
										<button class="btn btn-warning" type="button"
											ng-click="bulkUpdate() ;isCollapsed=true">
											<i class="fa fa-excel"></i> Bulk Update
										</button>
									</security:authorize>
									
									<span><button class="btn btn-success" type="button"
            							class="btn btn-success" id="excel"
            							data-ng-click="fileUpload()">
           									Port Invoice Upload
           								</button></span> 
									
									
									
									<div class="test"></div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>


		<div ng-if="type=='search'">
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
							<li><a>Trans Summary</a></li>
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
									<td class="td-actions text-center"  ng-hide="editorEnabled{{trindex}}"><span> <i
												class="fa  fa-pencil text-success text"
												data-ng-click="editdata(trindex)"></i></span>
										</td>
										
										<td class="td-actions text-center"  ng-show="editorEnabled{{trindex}}"><span> <i
												class="fa  fa-save text-success text"
												data-ng-click="savedata(objTranslationItem,trindex)"></i></span>
												
											<span> 	<i
												class="fa  fa-close text-danger text"
												data-ng-click="canceldata(trindex)"></i></span>
										</td>
										
										<td ng-repeat="column in messageHeaderList" ng-switch
											on="column.title" rowspan={{column.rowspan}}
											colspan={{column.colspan}}
											data-ng-class={hide:(!column.visible)}  >
											<span ng-show="column.id!='exp_arrive_date' && column.id!='mrn_no' 
											&& column.id!='acknowledge' && column.id!= 'stackusgtype' && column.id!= 'typeofactivity' "   >
											{{objTranslationItem[column.id]}}
											</span>
											
											<span ng-show="column.id=='exp_arrive_date' && !editorEnabled{{trindex}}" >
											{{objTranslationItem[column.id]}}
											</span>
											
											<span ng-show="column.id=='typeofactivity' && !editorEnabled{{trindex}}" >
											{{objTranslationItem[column.id]}}
											</span>
											
											<span ng-show ="column.id=='exp_arrive_date' &&  editorEnabled{{trindex}}" >
													<!-- <div class="col-md-7 inputGroupContainer"> -->
									<div class="input-group input-append date" id="validFromDate{{trindex}}">
										 
										<ng-bs3-datepicker data-ng-model="objTranslationItem.exp_arrive_date" date-format="DD/MM/YYYY" form-name="departureReportForm"
         name="exparrive" friendly-name="Departure Date"  />
									</div>
								<!-- </div> -->
											</span>
											<span ng-show="column.id=='mrn_no' && !editorEnabled{{trindex}}" >
											{{objTranslationItem[column.id]}}
											</span>
											
											<span ng-show="column.id=='stackusgtype' && !editorEnabled{{trindex}}" >
											{{objTranslationItem[column.id]}}
											</span>
											
											<span ng-show="column.id=='mrn_no' && editorEnabled{{trindex}}" >
											<input type="text" ng-model="objTranslationItem.mrn_no" class="form-control" style="width:100px">
											</span>
												<span ng-show="column.id=='acknowledge' && !editorEnabled{{trindex}}" >
											{{objTranslationItem[column.id]}}
											</span>
											
											<span ng-show="column.id=='acknowledge' && editorEnabled{{trindex}}" >
											<input type="text" ng-model="objTranslationItem.acknowledge" class="form-control"  style="width:100px">
											</span>
											
											<span ng-show="column.id=='stackusgtype' && editorEnabled{{trindex}}" >
											<select  ng-model="objTranslationItem.stackusgtype" class="form-control" style="width:150px">
											<option value="FULL"> FULL</option>
											<option value="ONE SIDE ACTIVITY"> One Side Activity</option>
											<option value="NOT LANDED CONTAINERS"> Not Landed Containers</option>
											<option value="EXPORT"> EXPORT</option>
											</select>
											</span>
											<span ng-show="column.id=='typeofactivity' && editorEnabled{{trindex}}" >
											<select  ng-model="objTranslationItem.typeofactivity" class="form-control" style="width:150px">
											<option value="">NIL</option>
											<option value="Load"> Load</option>
											<option value="Discharge"> Discharge</option>
											</select>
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
		</div>
		<br>
		<br>
			<div ng-if="type=='bulkUpdate'">
		 
			<div class="wrapper-md">
				<div class="panel panel-default panel-default-form">
					<div class="panel-heading panel-heading-form font-bold">
						<ol class="breadcrumb padding-left-0">
							<li><a>Bulk Update</a></li>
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
									<tr>
							<th class=" text-center">
								 <input type="checkbox"
								id="selectall" ng-model="bulkupdate.selectAll" ng-click="checkAll(selectAll)" />  
							</th>
							<th class="text-center">SHIPMENT</th>
							<th class="text-center">DISCHARGE VOYAGE</th>
							<th class="text-center">LOAD VOYAGE</th>
							<th class="text-center">DISCHARGE ROTATION</th>
							<th class="text-center">LOAD ROTATION</th>
							<th class="text-center">CUST</th>
							<th class="text-center">LOAD PORT</th>
							<th class="text-center">POT1</th>
							<th class="text-center">DESTNATION PORT</th>
							<th class="text-center">StackUsage Type</th>
							<th class="text-center">Activity Type</th>
						 <th class="text-center">Container</th>
							<th class="text-center">Check Digit</th>
						 
						</tr>

											
									</tr>

								</thead>
								<tbody ng-repeat="(trindex,objTranslationItem) in displayedCollection"
									ng-if="displayedCollection.length>0">
									<tr>
									<td colspan=1 class="text-center"><input type="checkbox"
								id="select" ng-model="objTranslationItem.select"
								ng-click="check(selectAll)" /></td>
								<td>{{objTranslationItem.shipment_term}}</td>
							<td>{{objTranslationItem.agent_voyage_number}}</td>
							<td>{{objTranslationItem.curr_voyage}}</td>
							<td>{{objTranslationItem.rotation_number}}</td>
							<td>{{objTranslationItem.load_rotation}}</td>
							<td>{{objTranslationItem.mlo}}</td>
							<td>{{objTranslationItem.load_port}}</td>							
							<td>{{objTranslationItem.pot1}}</td>
							<td>{{objTranslationItem.distination_port}}</td>
							<td>{{objTranslationItem.stackusgtype}}</td>
							<td>{{objTranslationItem.typeofactivity}}</td>
							<td>{{objTranslationItem.container_no}}</td>
							<td>{{objTranslationItem.check_digit}}</td>
										 
											
									</tr>
								</tbody>
							</table>
						</div>
						 
					</div>
					
			 
											
											
					<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
								
									<div class="col-md-6">
									    <div class="form-group">
        <label class="col-md-5 control-label"><b>StackUsage Type:</b></label>
        <div class="col-md-7">
    <select  ng-model="bulkupdate.stackusgtype" class="form-control" style="width:150px">
											<option value="FULL"> FULL</option>
											<option value="ONE SIDE ACTIVITY"> One Side Activity</option>
												<option value="NOT LANDED CONTAINERS"> Not Landed Containers</option>
												<option value="EXPORT"> EXPORT</option>
											</select>
      
         
        </div>
       </div>
       </div>
       	<div class="col-md-6">
       								    <div class="form-group">
        <label class="col-md-5 control-label"><b>Activity Type:</b></label>
        <div class="col-md-7">
    	<select  ng-model="bulkupdate.typeofactivity" class="form-control" style="width:150px">
											<option value="">NIL</option>
											<option value="Load"> Load</option>
											<option value="Discharge"> Discharge</option>
											</select>

      
         
        </div>
       </div>
       </div>
       
											<div class="col-md-12">
									
									<button class="btn btn-primary" type="button"
											ng-click="updateActivityType()">
											  Update
										</button>
									</div>
										 
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				</div>
			</div>
		</div>
		<div ng-if="type=='tdrsummary'">


			<div class="table-responsive ">
				<table
					class="table table-striped b-t b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class=" text-center">
								<!-- <input type="checkbox"
								id="selectall" ng-model="selectAll" ng-click="checkAll(selectAll)" /> -->
							</th>
							<th class="text-center">SHIPMENT</th>
							<th class="text-center">VOYAGE</th>
							<th class="text-center">POL</th>
							<th class="text-center">POD</th>
							<th class="text-center">FPOD</th>
							<th class="text-center">CUST</th>
							<th class="text-center">D20</th>
							<th class="text-center">D40</th>
							<th class="text-center">D45</th>
							<th class="text-center">M20</th>
							<th class="text-center">M40</th>
							<th class="text-center">M45</th>
							<th class="text-center">R20</th>
							<th class="text-center">R40</th>
							<th class="text-center">RI20</th>
							<th class="text-center">RI40</th>
							<th class="text-center">OOG20</th>
							<th class="text-center">OOG40</th>
							<th class="text-center">IMCO 5.1 / 5.2 20</th>
							<th class="text-center">IMCO 5.1 / 5.2 40</th>
							<th class="text-center">TOTAL TEUS</th>
							<th class="text-center">Weight</th>
							<th class="text-center">DH40</th>
							<th class="text-center">RH40</th>
							<th class="text-center">MH40</th>
							<th class="text-center">DI20</th>
							<th class="text-center">DI40</th>
							<th class="text-center">MI20</th>
							<th class="text-center">MI40</th>
						</tr>

					</thead>
					<tbody ng-repeat="objTranslationItem in rowCollection"
						ng-if="rowCollection.length>0">
						<tr>
							<td colspan=1 class="text-center"><input type="checkbox"
								id="select" ng-model="objTranslationItem.select"
								ng-click="check(selectAll)" /></td>
							<td>{{objTranslationItem.shipmentterms}}</td>
							<td>{{objTranslationItem.voyage}}</td>
							<td>{{objTranslationItem.pol}}</td>
							<td>{{objTranslationItem.pot1}}</td>
							<td>{{objTranslationItem.pod}}</td>
							<td>{{objTranslationItem.customershortname}}</td>
							<td>{{objTranslationItem.d20}}</td>
							<td>{{objTranslationItem.d40}}</td>
							<td>{{objTranslationItem.d45}}</td>
							<td>{{objTranslationItem.m20}}</td>
							<td>{{objTranslationItem.m40}}</td>
							<td>{{objTranslationItem.m45}}</td>
							<td>{{objTranslationItem.r20}}</td>
							<td>{{objTranslationItem.r40}}</td>
							<td>{{objTranslationItem.ri20}}</td>
							<td>{{objTranslationItem.ri40}}</td>
							<td>{{objTranslationItem.oog20}}</td>
							<td>{{objTranslationItem.oog40}}</td>
							<td>{{objTranslationItem.imc5120}}</td>
							<td>{{objTranslationItem.imc5140}}</td>
							<td>{{objTranslationItem.totalteus}}</td>
							<td>{{objTranslationItem.weight}}</td>
							<td>{{objTranslationItem.dh40}}</td>
							<td>{{objTranslationItem.rh40}}</td>
							<td>{{objTranslationItem.mh40}}</td>
							<td>{{objTranslationItem.di20}}</td>
							<td>{{objTranslationItem.di40}}</td>
							<td>{{objTranslationItem.mi20}}</td>
							<td>{{objTranslationItem.mi40}}</td>
						</tr>
					</tbody>
				</table>
			</div>

			<div>
				<div class="row book-widget-row form-horizontal"  >
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-4 col-md-offset-1 control-label">
									BR-VESSEL</label>
								<div class="col-md-6">

									<selectivity list="vesselList" property="transummary.vessel"
										id="transvesselId" ng-model="transummary.vessel"
										name="transvesselId" validation="required"
										friendly-name="VESSEL" form-name="transSummaryForm"></selectivity>



								</div>
							</div>

						
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-4 col-md-offset-2 control-label">BR-VOYAGE</label>
								<div class="col-md-6">

									<selectivity list="transvoyageList"
										property="transummary.voyage" id="transvoyageId"
										ng-model="transummary.voyage" name="transvoyageId"
										validation="required" friendly-name="BR-VOYAGE"
										form-name="transSummaryForm"></selectivity>


								</div>
							</div>
						</fieldset>
					</div>



					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-4 col-md-offset-2 control-label">BR-POL</label>
								<div class="col-md-6">

									<selectivity list="polList" property="transummary.pol"
										id="transummarypol" ng-model="transummary.pol"
										name="transummarypol" validation="required"
										friendly-name="BR-POL" form-name="transSummaryForm"></selectivity>



								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-4 col-md-offset-2 control-label">BR-POD</label>
								<div class="col-md-6">

									<selectivity list="polList" property="transummary.pod"
										id="transummarypod" ng-model="transummary.pod"
										name="transummarypod" validation="required"
										friendly-name="BR-POD" form-name="transSummaryForm"></selectivity>



								</div>
							</div>
						</fieldset>
					</div>



<div class="col-sm-12 col-md-6 col-lg-6">
						<fieldset>
						
							<div class="form-group ">
								<label class="col-md-4 col-md-offset-1 control-label">
									E-Mail</label>
								<div class="col-md-6">

									
									 <textarea class="form-control input-sm" ng-model="transummary.email"  validation="required"  friendly-name="EMAIL"
	          id="email" name="email" form-name="transSummaryForm"></textarea>
	          
							 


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
										<button class="btn btn-primary" type="button"
											ng-click="covertingBooking()">
											<i class="fa fa-plus"></i> Convert to Booking
										</button>
										<button class="btn btn-primary" type="button"
											ng-click="convertStackUsage()">
											<i class="fa fa-plus"></i> Convert to Stack Usage
										</button>

										<button class="btn btn-primary" type="button"
											ng-click="findBooking()">
											<i class="fa fa-plus"></i> FIND BOOKING EXISING
										</button>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
			<br>
			<br>
		 
		</div>
		</form>
		
		  <div  class="LoadingIndicator" style="display:none;">
  <div id="loading-bar-spinner">
  <div class="cg-busy-default-sign">
  <div class="cg-busy-default-spinner">
  <div class="bar1"></div>
  <div class="bar2"></div>
  <div class="bar3"></div>
  <div class="bar4"></div>
  <div class="bar5"></div>
  <div class="bar6"></div>
  <div class="bar7"></div>
  <div class="bar8"></div>
  <div class="bar9"></div>
  <div class="bar10"></div>
  <div class="bar11"></div>
  <div class="bar12"></div>
  </div><div class="cg-busy-default-text ng-binding">Loading...</div></div></div>
  </div>
	</div>
</div>


<script type="text/ng-template" id="findbookingexist.html">
 <div class="modal-header">
  <button type="button" class="close"  data-dismiss="modal">
  <span aria-hidden="true">&times;</span>
 <span class="sr-only">Close</span>
 </button>
 <h4 class="modal-title" id="myModalLabel">                    
 
 </h4>
 </div>
 <div class="modal-body">
 <form class="form-horizontal" role="form">  
<div class=" " ng-show="booknotexistsList.length==0">
No Record Found
</div>
 <div class=" " ng-show="booknotexistsList.length>0">
<div class="form-group">
 <h6 align="center">BOOKING'S NOT PRESENT</h6>
 <table class="table table-striped table-bordered" >
     <thead>
      <tr>
       <th>VOYAGE</th>
       <th>POL</th>
        <th>POD</th>
       <th>FPOD</th>      
       <th>CUST</th>
       <th>TOTAL TEUS</th>   
       <th>WEIGHT</th>
     
</tr>
</thead>


 <tbody>
      <tr>
      
        <tr ng-repeat="response in booknotexistsList">
       <td>{{response.voyage}}</td>
       <td>{{response.pol}}</td>
        <td>{{response.pot1}}</td>
       <td>{{response.pod}}</td>       
       <td>{{response.customershortname}}</td>
       <td>{{response.totalteus}}</td>
       <td>{{response.weight}}</td>

</tr>
</tbody>
</table>
</div>
</div>


 </form>
</div>
<div class="modal-footer">
<button type="button" class="ngdialog-button ngdialog-button-secondary" ng-click=closeThisDialog("Cancel")>Cancel</button>

</div>
</div>


    </script>
    
    <script type="text/ng-template" id="fileModal"> 
<div class="modal-header"> File Upload</div> 
 <div class="row">   
<div class="col-lg-12">    
<div class="col-lg-12">     
<input type="file" class="form-control btn-primary" name="pdffile" 
onchange="angular.element(this).scope().uploadFile(this)"  accept=".pdf" />    
</div>   </div>  </div>  
<div class="modal-footer">    
 
<button class="btn btn-info" type="button" ng-click="uploadMaterialIssueRecord()">OK</button>  
 <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>  
</div> </script>   

<script type="text/ng-template" id="modalDialogId6">  
<div class="padding-0">  
 <div class="panel panel-default padding-0">  
<div class="panel-heading font-bold">ERROR</div>  
<div class="panel-body">   <div style = "color:red;">Failed To Upload</div>   <div>    
<label id="id"> {{value}}</label>     </div>   <div class="form-actions">    <div class="row">  
 <div class="col-md-12">  
   <button class="btn btn-danger" ng-click="closeFileDialog()">OK</button>  
 </div>  
</div>  
   </div>  </div> </div></div>  </script>
      <script type="text/ng-template" id="exportCSV">

<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">
	  <table
								class="table table-striped b-t b-light table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
							<th class="text-center">Discharge Rotation No</th>
							<th class="text-center">Line Code</th>
							<th class="text-center">Container No </th>
							<th class="text-center">Check Digit</th>
							<th class="text-center">ISO Code</th>
							<th class="text-center">Designation</th>
							<th class="text-center">Stowage</th>
							<th class="text-center">Seal No</th>
							<th class="text-center">Cont Code</th>
							<th class="text-center">Origin Port</th>
							<th class="text-center"> Pol Loading</th>
							<th class="text-center">Main Port</th>
						 <th class="text-center">distination Port</th>
                            <th class="text-center">Consignee</th>
							<th class="text-center">Total Weight</th>
							<th class="text-center">IMCO</th>
						 <th class="text-center">UNNO</th>
                           <th class="text-center">IMCO Code 2</th>
							<th class="text-center">UNNO 2</th>
							<th class="text-center">IMCO Code 3</th>
							<th class="text-center">UNNO 3</th>
						 <th class="text-center">Reefer Set Temp</th>
                            <th class="text-center">Unit of Temp </th>
							<th class="text-center">OUT of GUAGE IND</th>
							<th class="text-center">Over Height</th>
						 <th class="text-center">Over Width Right</th>
							<th class="text-center">Over Width Left</th>
                              <th class="text-center">Over Length Front </th>
							<th class="text-center">Over Length Back</th>
							<th class="text-center">Load Rotation No</th>
							<th class="text-center">Terminal Id</th>
						     <th class="text-center">transhipment</th>
							<th class="text-center">containercategory</th>
							<th class="text-center">Rotation No</th>
		
						</tr>
	</thead><tbody ><tr ng-repeat="objTranslationItem in objTranslationItemList">
								<td>{{objTranslationItem.rotation_no}}</td>
                                <td>{{objTranslationItem.linecode}}</td>
							<td>{{objTranslationItem.container_no}}</td>
							<td>{{objTranslationItem.check_digit}}</td>
							<td>{{objTranslationItem.iso_code}}</td>
							<td>{{objTranslationItem.designation}}</td>
							<td>{{objTranslationItem.stackusage}}</td>		
								<td>{{objTranslationItem.seal_NO}}</td>
							<td>{{objTranslationItem.cONT_CODE}}</td>
							<td>{{objTranslationItem.origin_port}}</td>
							<td>{{objTranslationItem.pol}}</td>
							<td>{{objTranslationItem.mainport}}</td>
							<td>{{objTranslationItem.distination_PORT}}</td>
							<td>{{objTranslationItem.consignee}}</td>							
							<td>{{objTranslationItem.total_weight}}</td>
							<td>{{objTranslationItem.imco}}</td>
							<td>{{objTranslationItem.unno}}</td>
							<td>{{objTranslationItem.imco_CODE_2}}</td>
							<td>{{objTranslationItem.unno_2}}</td>
							<td>{{objTranslationItem.imco_CODE_3}}</td>
                             <td>{{objTranslationItem.unno_3}}</td>
							<td>{{objTranslationItem.reefer_SET_TEMP}}</td>
							<td>{{objTranslationItem.unit_OF_TEMP}}</td>
							<td>{{objTranslationItem.out_OF_GUAGE_IND}}</td>
							<td>{{objTranslationItem.over_HEIGHT}}</td>							
							<td>{{objTranslationItem.over_WIDTH_RIGHT}}</td>
							<td>{{objTranslationItem.over_WIDTH_LEFT}}</td>
							<td>{{objTranslationItem.over_LENGTH_FRONT}}</td>
							<td>{{objTranslationItem.over_LENGTH_BACK}}</td>
							<td>{{objTranslationItem.load_ROTATION_NO}}</td>
							<td>{{objTranslationItem.terminalid}}</td>	
                             <td>{{objTranslationItem.transhipment}}</td>
							<td>{{objTranslationItem.container_category}}</td>
							<td>{{objTranslationItem.rotation}}</td>
										 
											
									</tr>
								</tbody>
							</table>
   </div> 
<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Current Rotation</label>
								<div class="col-md-7">
								 	<input type="text" class="form-control input-sm"
										name="load_ROTATION_NO" id="load_ROTATION_NO"
										ng-model="objTranslationItem.load_ROTATION_NO" />


								</div>
							</div>

							 
						</fieldset>
					
					</div>
</div>

  </div>
 </div> 
</div>
<div class="modal-footer">

  <button class="btn btn-info" type="button" ng-click="update(objTranslationItem.load_ROTATION_NO)">Update</button>
 <button class="btn btn-danger" align="middle" type="button" ng-click="closeDialog()">Cancel</button>
</div>

 </script>