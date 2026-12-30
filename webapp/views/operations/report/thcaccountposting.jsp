<style>
.tableinvoice {
	height: 400px;
}

.ngdialog {
	z-index: 1000;
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 85%;
	position: absolute;
	top: 20%;
	left: 7%;
	margin: 0 auto;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="tscondetaForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-6 col-lg-6">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">VESSEL</label>
								<div class="col-md-7">
									<selectivity list="vesselList" property="translo.vessel"
										id="vessel_id" ng-model="translo.vessel" name="vessel_id"
										friendly-name="VESSEL" form-name="tscondetaForm"></selectivity>
								</div>
							</div>


							<div class="form-group ">
								<label class="col-md-5 control-label">FROM DT</label>
								<div class="col-md-7 ">
									<div class="input-group input-append date" id="fromdateDate">
										<input type="text" class="form-control input-sm"
											name="fromdate" id="fromdate" ng-model="translo.fromdate"
											placeholder='dd/mm/yyyy' friendly-name="FROM DATE"
											validation="required" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">POT</label>
								<div class="col-md-7">
									<!-- <selectivity list="portList" property="translo.pot" id="pot_id"
										ng-model="translo.pot" name="pot_id" friendly-name="POT"
										form-name="tscondetaForm"></selectivity>
										 -->

									<select ng-model="pot" multiple="multiple" id="pot_id"
										name="pot_id"
										ng-options="option.id as option.text for option in portList">
									</select>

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
					<div class="col-sm-12 col-md-6 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">VOYAGE</label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="translo.voyage"
										id="voyage_id" ng-model="translo.voyage" name="voyage_id"
										friendly-name="VOYAGE" form-name="tscondetaForm"></selectivity>
								</div>
							</div>


							<div class="form-group ">
								<label class="col-md-5 control-label">TO DT</label>
								<div class="col-md-7 ">
									<div class="input-group input-append date" id="todateDate">
										<input type="text" class="form-control input-sm" name="todate"
											id="todate" ng-model="translo.todate"
											placeholder='dd/mm/yyyy' friendly-name="TO DATE"
											validation="required" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">ROTATION NO</label>
								<div class="col-md-7">
									<selectivity list="rotationList" property="translo.rotation"
										id="rotation_id" ng-model="translo.rotation"
										name="rotation_id" friendly-name="ROTATION"
										form-name="tscondetaForm"></selectivity>
								</div>
							</div>
						</fieldset>
						
					<!-- 	<div class="form-group">
										<label class="col-md-5 control-label">File Upload <span
											style="color: red;"> * </span></label>
										<div class="col-md-7">
											<div class="input-group">
												<input type="file" class="form-control btn-primary"
													name="excelfile" ng-model="excelfile"
													onchange="angular.element(this).scope().uploadFile(this)" />

												<span class="input-group-btn ">
													<button class="btn btn-info input-sm" type="button"
														ng-click="adduploadfiles()" data-toggle="tooltip"
														title="Add File" form-name="purchaseInvoiceForm">
														<i class="fa fa-plus"></i>
													</button>
												</span>
											</div>
										</div>
									</div>
						
						
							<div class="col-sm-12 col-md-12 col-lg-12c">
									<div class=""
											ng-repeat="(tIndex, filelist) in translo.fileList">
											<a id="tbnewExport{{tIndex}}" style="display: none"
												href="quotationfilePath/{{filelist.invoiceno}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{$index+1}} )
												<a href="quotationfilePath/{{filelist.invoiceno}}/{{filelist.filename}}"
													download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>

											<div ng-if="filelist.invoiceno==''">
												<button class="btn btn-default input-sm" type="button"
													ng-click="deleteuploadfiles(filelist.filename)"
													data-toggle="tooltip" title="Delete file">
													<i class="fa fa-trash"></i>
												</button>
											</div>

										</div>
									</div> -->
									
									
									
									
									
									
									
									
									       <div class="form-group">
                    <label for="inputPassword" class="control-label col-md-5">File Upload<span style="color: red;">*</span></label>
                   <div class="col-md-7">
                    <div class="input-group">
								  <input type="file" class="form-control btn-primary" name="file" 
								  ng-model="file" validation="required" friendly-name="File Upload" form-name="purchaseInvoiceForm"
								  onchange="angular.element(this).scope().uploadFile(this)" />
								  
								  	<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-disabled="translo.addblock" ng-click="adduploadfiles()" data-toggle="tooltip" title="Add File">
											<i class="fa fa-plus"></i>
										</button>
									</span>
									</div>
                   </div>
                  </div>
					
					<div class="col-sm-12 col-md-12 col-lg-12c">
						<div class="" ng-repeat="(tIndex, filelist) in translo.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
												href="vpaPath/{{filelist.piaNo}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> 
												<div ng-if="filelist.piaNo!=''">
												{{tIndex+1}} )
												<a href="vpaPath/{{filelist.piaNo}}/{{filelist.filename}}"
													download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>
													</div>
											<!-- <div ng-if="filelist.piaNo!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											</div> -->
											
											<div ng-if="filelist.piaNo==''">
											{{tIndex+1}} ) <a style="color:green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
											</div>
							
							</div>
					</div>
									
									
									
									
									
									
									
									
									
									
									
									
									
									
									
									
									
									
									
									
									
									
									
									
									
									
									
						
					</div>
					
					

				</div>
				<span style="color: red">* Rotation No. and Line Code Search only
					for Invoice approval</span>

				<div ng-if="messageHeaderList.length > 0"
					ng-show="type!='invoiceapprove' &&  type!='invoiceapproveold'">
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
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button"
											ng-click="submit() ;isCollapsed=true">
											<i class="fa fa-save"></i> Submit
										</button>
										<button class="btn btn-info" type="button" ng-click="reset()">
											<i class="fa fa-refresh"></i> Reset
										</button>
										<button class="btn btn-primary" data-ng-click="exportData()"
											type="button">
											<i class="fa fa-print"></i> Export Excel
										</button>

										<button class="btn btn-primary"
											data-ng-click="exportTranscostExcel()" type="button">
											<i class="fa fa-print"></i> T/S REV AND COST REPORT
										</button>

										<button class="btn btn-primary"
											data-ng-click="exportTranscostAllDataExcel()" type="button">
											<i class="fa fa-print"></i> FULL CYCLE T/S THC
										</button>
										<button class="btn btn-info" data-ng-click="invoiceapproval()"
											type="button">
											<i class="fa fa-approve"></i> INVOICE APPROVAL
										</button>

										<!-- <button class="btn btn-info" data-ng-click="invoiceapprovalold()"
											type="button">
											<i class="fa fa-approve"></i> INVOICE APPROVAL OLD
										</button> -->
										<button class="btn btn-info"
											data-ng-click="invoiceapprovallist()" type="button">
											INVOICE APPROVED LIST</button>
									</div>
									<div class="col-md-12">
									<security:authorize access="hasRole('${form_code}_${export}')">
										<button class="btn btn-success" type="button"
											ng-click="exportCSV()">
											<i class="fa fa-excel"></i> Discharge List CSV
										</button>
									</security:authorize>
									<security:authorize access="hasRole('${form_code}_${export}')">
										<button class="btn btn-success" type="button"
											ng-click="exportLoadlistCSV()">
											<i class="fa fa-excel"></i> Load List CSV
										</button>
									</security:authorize>
									
									<button class="btn btn-primary" type="button"
											data-ng-click="exportPortInvoice()">
											<span class="fa fa-file-excel-o"></span> Download Discrepancy Report
											<a id="containerExport" stype="display:none"
												href="filePath/PortInvoice.xlsx"
												download="PortInvoice.xlsx"></a>
									</button>
										
									</div>
										<div class="excel"></div>
									<div class="test"></div>

								</div>
							</div>
						</div>
					</div>
				</div>
		</div>

		<div class="panel-body " st-table="displayedCollection"
			st-safe-src="rowCollection"
			ng-show="type!='invoiceapprove' &&  type!='invoiceapproveold'">
			<div class="table-responsive ">
				<table
					class="table table-striped b-t b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th></th>
							<th class="width_7 text-center"
								data-ng-repeat="column in messageHeaderList "
								st-sort="{{column.id}}" data-ng-class={hide:(!column.visible)}
								rowspan={{column.rowspan}} colspan={{column.colspan}}>{{column.title}}</th>
						</tr>

					</thead>
					<tbody ng-repeat="objTranslationItem in displayedCollection"
						ng-if="displayedCollection.length>0">
						<tr>
							<td>
								<button ng-click="findAccount(objTranslationItem)"
									class="btn btn-sm  btn-primary" type="button"
									data-toggle="tooltip" title="Jv Split" ng-disabled="disabled">
									<i class="fa fa-list-alt"></i>
								</button>
							</td>
							<td ng-repeat="column in messageHeaderList"
								data-ng-class={hide:(!column.visible)}>
								{{objTranslationItem[column.id]}}</td>
						</tr>
						<tr
							ng-repeat="objTranslationItemsub in objTranslationItem.subdata"
							ng-if="objTranslationItem.subdata.length>0">
							<td></td>
							<td ng-repeat="column in messageHeaderList"
								data-ng-class={hide:(!column.visible)}>
								{{objTranslationItemsub[column.id]}}
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
		<div class="panel-body " ng-show="type=='invoiceapprove'">

			<div>

				<table class="table table-striped table-bordered">
					<thead>
						<tr>
							<th colspan=1 class="width_1 text-center" rowspan=1></th>
							<th colspan=1 class="width_9 text-center" rowspan=1></th>
							<th class="width_10 text-center" colspan=1>T/S THC COST AED</th>
							<th class="width_10 text-center" colspan=1>T/S THC COST USD</th>
							<th class="width_10 text-center" colspan=1>ACCRUALS FOR T/S
								THC (USD)</th>
							<th colspan=1 class="width_1 text-center" rowspan=1></th>
							<th colspan=1 class="width_10 text-center" rowspan=1>PORT
								INVOICE AMOUNT</th>
							<th colspan=1 class=" width_9 text-center" rowspan=1>PORT
								INVOICE NO</th>
							<!-- <th colspan=1 class=" width_9 text-center" rowspan=1>VOYAGE</th>				 -->
							<th colspan=1 class=" width_5 text-center" rowspan=1>STATUS</th>
							<th colspan=1 class="width_9 text-center" rowspan=1>REMARKS</th>

						</tr>

					</thead>
					<tbody>
						<tr ng-repeat="(trIndex, row) in invoiceapprovData">
							<td class=" width_1"><label class="i-checks m-b-none">
									<input 
									type="checkbox" ng-model="row.select" id="section{{trIndex}}"
									ng-click="checkvalidate(row)" ng-disabled="row.status=='Approved'?true:false"> <i></i>
							</label></td>

							<!-- <td class=" width_9" ng-if="row.typedata.includes('LADEN')">{{row.typedata}}
								-{{row.cont20+row.cont40 + row.contOOG20+row.contOOG40+row.contIMCO20+row.contIMCO40}}</td>
								
							<td class=" width_9" ng-if="row.typedata.includes('EMPTY')">{{row.typedata}}
								-{{row.cont20+row.cont40}}</td> -->

							<td class=" width_9">{{row.typedata}}
								-{{row.cont20+row.cont40 +row.contIMCO20+row.contIMCO40}}</td>
								
							<td class="width_9"><input type="text"
								ng-model="row.thccostaed"
								class="form-control input-sm text-right" id="thccost{{trIndex}}"
								ng-change="floatchange(row)"
								ng-disabled="row.status=='Approved'?true:false"></td>
							<td class=" width_9"><input type="text"
								ng-model="row.thccostusd" id="thccost{{trIndex}}"
								class="form-control input-sm text-right" disabled></td>

							<td class=" width_9"><input type="text"
								ng-model="row.accrualsthc" id="accrualsthc{{trIndex}}"
								class="form-control input-sm text-right" disabled></td>

							<!-- 	<td class=" width_9"><input type="text"
								ng-model="row.tblcyfocost" id="tblcyfocost{{trIndex}}"  
								class="form-control input-sm text-right" disabled></td> -->


							<td class=" width_1"><button
									ng-click="findContainer(row,trIndex,row.typedata)"
									class="btn btn-sm  btn-primary" type="button"
									data-toggle="tooltip" title="Find Containers">
									<i class="fa fa-list-alt"></i>
								</button></td>
							<td class=" width_9"><input type="text"
								ng-model="row.port_invoice_cost" id="portcost{{trIndex}}" 
								class="form-control input-sm text-right"
								disabled></td>
							<td class=" width_9"><input type="text"
								ng-model="row.invoice_no" id="invoiceno{{trIndex}}" ng-blur="checkspeacial(row.invoice_no,trIndex,row)"
								class="form-control input-sm"
								ng-disabled="row.status=='Approved'?true:false"></td>
							<!-- <td> <selectivity list="row.voyageList" property="row.voyage" id="voyage_id" ng-model="row.voyage"></selectivity></td> -->

							<td class=" width_9"><input type="text"
								ng-model="row.status" id="status{{trIndex}}"
								class="form-control input-sm  " disabled></td>
							<td class=" width_9"><textarea ng-model="row.remarks"
									id="remarks" rows="2" class="form-control "
									ng-disabled="row.status=='Approved'?true:false"></textarea></td>

						</tr>
						<tr style="background-color: #d0c7c7">
							<td colspan=2><Center>TOTAL</Center></td>
							<td class="text-right">{{thccostaedTotal}}</td>
							<td class="text-right">{{thccostusdTotal}}</td>
							<td class="text-right">{{accrualsthcTotal}}</td>
							<!-- <td class="text-right">{{invoiceapprovData|sumByKey:'tblcyfocost'}}</td> -->

<td class=" width_1"><button
									ng-click="openLoadWisedata()"
									class="btn btn-sm  btn-primary" type="button"
									data-toggle="tooltip" title="Load wise Accruals">
									<i class="fa fa-list-alt"></i>
								</button></td>
							<td class="text-right">{{port_invoice_costTotal}}</td>
							<!-- 	<td></td> -->
							<td></td>
							<td></td>
							<td></td>
						</tr>

					</tbody>
				</table>

			</div>
			
			<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-12">
					<div class="content">
						<div class="form-actions">
							<div class="row">
								<div class="col-md-12">
<button
									ng-click="openVoyageWisedata()"
									class="btn btn-sm  btn-primary" type="button"
									data-toggle="tooltip" title="Voyage wise Accruals">
									<i class="fa fa-list-alt"></i>
								</button>
									<button class="btn btn-success" type="button"
										ng-click="insertinvoicedata('Approved')"
										ng-disabled="invoiceapprovData[0].status=='Approved' && invoiceapprovData[1].status=='Approved' && invoiceapprovData[2].status=='Approved' && invoiceapprovData[3].status=='Approved'?true:false">
										<i class="fa fa-check"></i> Approve
									</button>

									<button class="btn btn-danger" type="button"
										ng-click="insertinvoicedata('Rejected')"
										ng-disabled="invoiceapprovData[0].status=='Approved' && invoiceapprovData[1].status=='Approved' && invoiceapprovData[2].status=='Approved' && invoiceapprovData[3].status=='Approved'?true:false">
										<i class="fa fa-close"></i> Reject
									</button>
									
									<button class="btn btn-info" type="button"
										ng-click="checkReason(invoiceapprovData[0].reason)"
										ng-disabled="invoiceapprovData[0].reason==null || invoiceapprovData[0].reason=='' ||  invoiceapprovData[0].reason==undefined">
										<i class="fa fa-reason"></i> Reason
									</button>

								</div>
								<div class="excel"></div>

							</div>
						</div>
					</div>
				</div>
			</div>
		</div>

		</form>
	</div>
</div>
<!--<th></th><td>{{container.loading_id}}</td>-->
<script type="text/ng-template" id="findcontainerdetails">

<div class="modal-header"> Container Details </div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">
 
 <span>ACCRUALS FOR T/S THC {{accrualsthc}}</span> 
<br>
 <span style="width: 15px; height: 15px; float: left; background-color:#ff3232 !important"></span><span>
           * CYFO LOADING NOT APPROVED.</span><br>
 <span style="width: 15px; height: 15px; float: left; background-color:#ff8000 !important"></span><span>
           * TBL LOADING NOT APPROVED.</span>
<br>
	  <table border=1 cellspacing=0 cellpadding=0
	             bordercolor="#808080"
	             class="table table-striped table-hover dataTable no-footer booksfixed">
		     <thead class="tr-thead dataTables-Main-Head">
<tr>
<th>   <div class="width_1">
           <label class="i-checks m-b-none checkbox">
            <input type="checkbox" data-ng-click="selectAll(selectall)" 
                 data-ng-model="selectall" /><i></i> 
            </label>
           </div>  </th>
<th>SL.NO</th>
<th>ID</th>
<th>CONTAINER NO</th>
<th>TYPE</th>
<th>AMOUNT</th> 
<th>CONN VOYAGE</th>
<th>EX VOYAGE</th>
<th>SHIPMENT</th>
<th>REMARKS</th>
 
</tr>		     	


		     </thead>
	     
	     	<tbody class="tr-tbody"  ng-if="lcontainerDetail.length > 0" >
		      <tr ng-repeat="(trIndex, container)  in lcontainerDetail" ng-init="$rowIndex = $index"  >
	<td class=" width_1" ng-if="container.invoiceapprovalId == 1"><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="container.is_invoiced"  ng-click="clickfun(container,trIndex)"
										 disabled > <i></i>
								</label></td>
	<td class=" width_1" ng-if = "container.invoiceapprovalId == 0" ><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="container.is_invoiced"  ng-click="clickfun(container,trIndex)"
										 > <i></i>
								</label></td>
<td><center><b>{{$index + 1}}</b></center></td>
<td>{{container.loading_id}}</td>
		    <td  ng-if="container.checkappornot=='Not Approved' && container.shipmentterms=='CYFO'" style="Background:#ff3232">{{container.container_no}}</td>
<td  ng-if="container.checkappornot=='Not Approved' && container.shipmentterms=='TBL'" style="Background:#ff8000">{{container.container_no}}</td>
  <td  ng-if="container.checkappornot=='Approved'" >{{container.container_no}}</td>
<td  ng-if="container.checkappornot=='Not Approved'  && container.shipmentterms=='CYFO'" style="Background:#ff3232">{{container.slot_size}}-{{container.contr_type}}</td>
<td  ng-if="container.checkappornot=='Not Approved'  && container.shipmentterms=='TBL'" style="Background:#ff8000">{{container.slot_size}}-{{container.contr_type}}</td>
<td  ng-if="container.checkappornot=='Approved'">{{container.slot_size}}-{{container.contr_type}}</td> 
<td  ng-if="container.checkappornot=='Not Approved'  && container.shipmentterms=='CYFO'" style="Background:#ff3232"><input type="text"
								ng-model="container.rate" class="form-control input-sm text-right"
								 > {{}}</td>
<td  ng-if="container.checkappornot=='Not Approved'  && container.shipmentterms=='TBL'" style="Background:#ff8000"><input type="text"
								ng-model="container.rate" class="form-control input-sm text-right"
								 > {{}}</td>
<td  ng-if="container.checkappornot=='Approved'"  ><input type="text"
								ng-model="container.rate" class="form-control input-sm text-right"
								 > {{}}</td>
  <td  ng-if="container.checkappornot=='Not Approved'  && container.shipmentterms=='CYFO'" style="Background:#ff3232">{{container.conn_voyage}}</td>
<td  ng-if="container.checkappornot=='Not Approved'  && container.shipmentterms=='TBL'" style="Background:#ff8000">{{container.conn_voyage}}</td>
<td  ng-if="container.checkappornot=='Approved'" >{{container.conn_voyage}}</td>
  <td  ng-if="container.checkappornot=='Not Approved'  && container.shipmentterms=='CYFO'" style="Background:#ff3232">{{container.dischargevoyage}}</td>

<td  ng-if="container.checkappornot=='Not Approved'  && container.shipmentterms=='TBL'" style="Background:#ff8000">{{container.dischargevoyage}}</td>
<td  ng-if="container.checkappornot=='Approved'" >{{container.dischargevoyage}}</td>
<td > {{container.shipmentterms}}</td>
<td > {{container.remarks}}</td>
		      </tr>
		    <tr>
	<td> </td>
	<td></td>
<td>TOTAL </td>
<td colspan = "2"><input type="text"
								ng-model="totalrate" class="form-control input-sm text-right"
								id="totalrate" > {{}}</td>
</tr>
	     	</tbody>
		    <tbody ng-repeat="bookingSummary in lcontainerDetail" ng-if="lcontainerDetail.length < 0">
		       <tr>
		       <td colspan="6" class="text-center">No Records Found</td>
		       </tr>


		    </tbody>

		   
	   </table>
   </div> 
  </div>
 </div> 
</div>
<div class="modal-footer">
 <button class="btn btn-danger" type="button" ng-click="submitConDetails()">Submit</button>
 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
</div>
 </script>

 <!-- <button class="btn btn-success" type="button" ng-click="ok()">POST COST</button>  -->


<script type="text/ng-template" id="invoiceapproveDateallocation">  
 <div class="modal-header">
                <button type="button" class="close" 
                   data-dismiss="modal" ng-click="closeDialog()">
                       <span aria-hidden="true">&times;</span>
                       <span class="sr-only">Close</span>
                </button>
                <h4 class="modal-title" id="myModalLabel">
                     
                </h4>
            </div>
            
 


            <div class="modal-body">
        
                <form class="form-horizontal" role="form">
                <div>
                  <div class="form-group">
                    <label  class="col-sm-2 control-label"
                              for="inputEmail3">PIA DATE</label>
                    <div class="col-sm-4">
 

  <div class="input-group input-append date" id="datetimepicker1">
          <input type="text" class="form-control input-sm" name="dataOfIssue" id="dataOfIssue" ng-model="dataOfIssue" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
                  </div><br><br>
           
                   </div>
                 </form>
          
            </div>
            
         
            <div class="modal-footer">
                  <button class="btn btn-primary" ng-click="confirm()">POST</button>
             <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
            </div>
        </div>


  </script>

  <script type="text/ng-template" id="loadingWIseAccurals">  
   <div class="modal-header">
                <button type="button" class="close" 
                   data-dismiss="modal" ng-click="closeDialog()">
                       <span aria-hidden="true">&times;</span>
                       <span class="sr-only">Close</span>
                </button>
                <h4 class="modal-title" id="myModalLabel">
                     
                </h4>
            </div>
             
            <div class="modal-body">
        
                <table border=1 cellspacing=0 cellpadding=0
	             bordercolor="#808080"
	             class="table table-striped table-hover dataTable no-footer booksfixed">
   <thead class="tr-thead dataTables-Main-Head">
				<tr>
					<th><span>ID</span></th>
					<th><span>ACCRUALS FOR T/S THC (USD)</span></th>
                    <th>THC COST(AED)</th>
					<th>THC COST(USD)</th>
					<th>VOYAGE</th>
					 
				</tr>
 </thead>
				<tr ng-repeat='(key, value) in invoiceapprovData[0].loadwisethc'>
					<td><span>{{key}}</span></td>
					<td><span>{{value.ACCURALTHC}}</span></td>
				<td><input type="text" ng-model="value.THCCOSTAED" class="form-control input-sm text-right" ng-disabled="true"></td>
					<td>{{value.THCCOSTAED|checkfunction:''}}</td>
					<td><span>{{value.VOYAGE}}</span></td>
					 
				</tr>


			</table>
    </div>
            
         
            <div class="modal-footer">
                
             <button class="btn btn-danger" type="button"  ng-click="closeDialog()">Cancel</button>
            </div>
        </div>
  </script>
  
  
  <script type="text/ng-template" id="voyageWIseAccurals">  
   <div class="modal-header">
                  <button type="button" class="close" 
                   data-dismiss="modal"  ng-click="closeDialog()">
                       <span aria-hidden="true">&times;</span>
                       <span class="sr-only">Close</span>
                </button>
                <h4 class="modal-title" id="myModalLabel">
                     
                </h4>
            </div>
             
            <div class="modal-body">
        
                <table border=1 cellspacing=0 cellpadding=0
	             bordercolor="#808080"
	             class="table table-striped table-hover dataTable no-footer booksfixed">
   <thead class="tr-thead dataTables-Main-Head">
<tr>
					<th> </th>
					<th><span>Balance provision available as per ledger </span></th>
 					<th>Amount to be allocated as per current voucher </th>
 					<th> </th>
				</tr>
				<tr>
					<th rowspan=2><span>VOYAGE</span></th>
					<th><span> ACCRUALS FOR T/S THC (USD)</span></th>
 					<th>THC COST(USD)</th>
 					<th rowspan=2>Partial Alloc</th>
				</tr>
 </thead>
				<tr ng-repeat='(key, value) in invoiceapprovData[0].voywisethc'>
<td><span>{{value.VOYAGE}}</span></td>
					<td><span class="text-right" >{{value.ACCURALTHC}}</span></td>
				<td><input type="text" ng-model="value.THCCOST" class="form-control input-sm text-right" ng-disabled="true"></td>
					 
					<td><label class="i-checks m-b-none"> <input
							type="checkbox" ng-model="value.allocType"><i></i>
					</label></td>
				</tr>

	<tr style="background-color: #d0c7c7">
							<td colspan=1><Center>TOTAL</Center></td>
							<td class="text-right">{{invoiceapprovData[0].voywisethc|sumByMap:'ACCURALTHC'}}</td>
							<td class="text-right">{{invoiceapprovData[0].voywisethc|sumByMap:'THCCOST'}}</td>
 							 
							<td></td>
						</tr>
			</table>
    </div>
            
         
            <div class="modal-footer">
                  <button class="btn btn-primary" ng-click="Confrimdata()">OK</button>
             <button class="btn btn-danger" type="button" ng-click="closeLoadwise()">Cancel</button>
            </div>
        </div>
  </script>