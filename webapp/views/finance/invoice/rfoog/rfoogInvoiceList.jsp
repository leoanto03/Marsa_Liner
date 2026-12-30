
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<input type="hidden" value="${form_code}" id="form_code_id">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="stackusageForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
				<br>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							   <div class="form-group">
        <label class="col-md-5 control-label">
       Rotation Number
         <span style="color: red;"> *</span>
        </label>
        <div class="col-md-7" >
        <div class="input-group">
         <input type="text" class="form-control input-sm"
          ng-model="rfoog.rotationno" name="rotationno" validation="required" 
          friendly-name="Rotation No"
											form-name="TenderCalenderForm">
        </div>
        </div>
       </div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
						<div class="form-group ">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
									<div class="input-group">
											<selectivity list="mlomaster" property="rfoog.customer"
											id="customer" ng-model="rfoog.customer" name="customer"
											validation="required" friendly-name="Customer"
											form-name="TenderCalenderForm" ></selectivity>
									</div>



								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
						<div class="form-group ">
								<label class="col-md-5 control-label">Charges</label>
								<div class="col-md-7">
									<div class="input-group">
											<selectivity list="chargeList" property="rfoog.chargetype"
											id="chargetype" ng-model="rfoog.chargetype" name="chargetype"
											validation="required" friendly-name="Customer"
											form-name="TenderCalenderForm" ></selectivity>
									</div>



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
											ng-click="submit()">
											<i class="fa fa-search"></i> Search Pending Invoice
										</button>
										<button class="btn btn-info" type="button"
											ng-click="generateinvoice()" ng-if="rowCollection.length>0"
											id="generateinvoice">
											<i class="fa fa-plus"></i> Generate Invoice
										</button>
										<button class="btn btn-danger" type="button"
											ng-click="getTranslationList()">
											<i class="fa fa-search"></i> view
										</button>

									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
		</div>


		<div class="wrapper-md">
			<div class="panel panel-default panel-default-list"
				st-table="displayedCollection" st-safe-src="listCollection"
				ng-if="type=='search'">
				<%@include file="/views/layout/panel-header.jsp"%>

				<div class="panel-body float-left padding-0"
					st-table="displayedCollection" st-safe-src="listCollection">
					<div class="table-responsive ">
						<table id="dt_basic"
							class="table table-striped table-bordered table-hover dataTable no-footer"
							width="100%" role="grid" aria-describedby="dt_basic_info">
							<thead class="dataTables-Main-Head">
								<tr role="row">
									<th class="width_1"></th>
									<th class="sorting width_12" st-sort="invoiceno">Invoice
										No</th>
									<th class="sorting width_12" st-sort="invoicedt">Rotation No</th>
									<th class="sorting width_25" st-sort="customer">Customer</th>
									<th class="sorting width_25" st-sort="mlo">Payer</th>
									<th class="sorting width_25" st-sort="mlo">Tariff Id</th>
									<th class="sorting width_12" st-sort="blrelated">Currency</th>
											<th class="sorting width_12" st-sort="blrelated">Tc Amount</th>
													<th class="sorting width_12" st-sort="blrelated">Bc Amount</th>
									<th class="width_15">Action</th>
									<!--  <th class="width_15">Vsl/Voyinc</th> -->
								</tr>
							</thead>
							<tbody class="dataTables-Main-Body">
								<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
									ng-repeat="objTranslationItem in displayedCollection">
									<td cs-select="objTranslationItem"></td>
								<td><span tooltip="{{objTranslationItem.invoiceno}}"
										class="tool-tip-span" ng-bind="objTranslationItem.invoiceno"></span>
									</td>
									<!-- <td>
         <span tooltip="{{objTranslationItem.InvoiceNo}}" class="tool-tip-span" ng-bind="objTranslationItem.InvoiceNo"></span>
       </td> -->
									<td><span tooltip="{{objTranslationItem.rotationno}}"
										class="tool-tip-span" ng-bind="objTranslationItem.rotationno"></span>
									</td>
									<td><span tooltip="{{objTranslationItem.customer}}"
										class="tool-tip-span"
										ng-bind="objTranslationItem.customer"></span></td>
									<td><span tooltip="{{objTranslationItem.payer}}"
										class="tool-tip-span" ng-bind="objTranslationItem.payer"></span>
									</td>
									<td><span tooltip="{{objTranslationItem.tariffid}}"
										class="tool-tip-span" ng-bind="objTranslationItem.tariffid"></span>
									</td>
									<td><span tooltip="{{objTranslationItem.currency}}"
										class="tool-tip-span" ng-bind="objTranslationItem.currency"></span>
									</td>
								<td><span tooltip="{{objTranslationItem.tcamount}}"
										class="tool-tip-span" ng-bind="objTranslationItem.tcamount | number:2"></span>
									</td>
									<td><span tooltip="{{objTranslationItem.bcamount}}"
										class="tool-tip-span" ng-bind="objTranslationItem.bcamount | number:2"></span>
									</td>
									<td class="td-actions text-center"><security:authorize
											access="hasRole('${form_code}_${print}')">  
							    &nbsp;&nbsp;<span
												ng-click="printGeneralInvoiceDiv(objTranslationItem.invoiceno)"
												id="{{objTranslationItem.InvoiceNo}}"
												class=" glyphicon glyphicon-print "
												style="cursor: pointer; color: gray;"></span>
										</security:authorize> &nbsp;&nbsp; <%--  <security:authorize access="hasRole('${form_code}_${send_mail}')"> --%>
										<span class="padding-both-side-2"><i
											class="icon-envelope red"
											data-ng-click="sendMail(objTranslationItem.InvoiceNo)"
											style="cursor: pointer; color: gray;"></i></span> <%--  </security:authorize> --%>
										<security:authorize
											access="hasRole('${form_code}_${approve}')">
											<span
												ng-if="(objTranslationItem.creditnotenumber=='' || objTranslationItem.creditnotenumber==null) && objTranslationItem.reverseapproval=='Y'">
												<i class="fa fa-undo text-success-dker text"
												title="Reverse Invoice" style="cursor: pointer;"
												data-ng-click="reverseGeneralInvoiceDiv(objTranslationItem.InvoiceNo)"></i>
											</span>
										</security:authorize></td>




									<!--  <td> 
	
        <label class="i-checks"  style="padding-left: 6%;"> <input type="checkbox" class="checkbox style-0" ng-true-value='true' ng-false-value='false'
							ng-model="objTranslationItem.chkvoyage" name="checkvoyage{{trIndex}}" id="chkvoy{{trIndex}}" ng-change ="Checkvoyage(objTranslationItem.chkvoyage)"/> <i></i>
										</label>

					</td>   -->


								</tr>
							</tbody>
						</table>
					</div>

					<footer class="panel-footer">
						<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
					</footer>
				</div>
			</div>

			<div class="panel panel-default panel-default-list"
				st-safe-src="displayedCollection1" st-safe-src="rowCollection"
				ng-if="type!='search'">

				<div class="panel-body float-left padding-0"
					st-table="displayedCollection1" st-safe-src="rowCollection"
					style="width: 100%">
					<%@include file="/views/layout/panel-header.jsp"%>
					<div class="table-responsive ">
						<table id="dt_basic1"
							class="table table-striped table-bordered table-hover dataTable no-footer"
							width="100%" role="grid" aria-describedby="dt_basic1_info">

							<thead class="dataTables-Main-Head">
								<tr>
									<th class="width_5" st-sort="">Select</th>
									<th class="width_12" st-sort="">Find Cont</th>
									<th class="width_12" st-sort="stackusageId">Rotation No</th>
									<th class="width_12" st-sort="customer">Customer</th>
									<th class="width_12" st-sort="payername">Payer</th>
									<!--         <th class="width_12" st-sort="voyage">Voyage</th> -->
									<th class="width_12" st-sort="exvoyage">Charge Type</th>
									<th class="width_12" st-sort="pol">Tariff Id</th>
									<th class="width_12" st-sort="pod">Currency</th>
									<th class="width_12" st-sort="stackcost">Exchange Rate</th>
									<th class="width_12" st-sort="costActivityType">BC Amount</th>
									<th class="width_12" st-sort="stackActivityType">TC Amount</th>

				


								</tr>
							</thead>

							<tbody class="dataTables-Main-Body">
								<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
									ng-repeat="data in displayedCollection1 ">
									<td ng-if="(data.tariffid==null && data.currency==null)"><label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="data.select"
											id="section{{trIndex}}"
											ng-click="checkAlert(displayedCollection1,$index)"
											
											disabled="true">
											<i></i>
									</label></td>
											<td ng-if="(data.tariffid!=null && data.currency==null)"><label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="data.select"
											id="section{{trIndex}}"
											ng-click="checkAlert(displayedCollection1,$index)"
											
											disabled="true">
											<i></i>
									</label></td>
									
										<td ng-if="(data.tariffid!=null && data.currency!=null)"><label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="data.select"
											id="section{{trIndex}}"
											ng-click="checkAlert(displayedCollection1,$index)"
											
									>
											<i></i>
									</label></td>
									<td class="width_12"><button
											ng-click="findContainer(data)"
											class="btn btn-sm  btn-primary" type="button"
											data-toggle="tooltip" title="Find Containers"
											ng-disabled="disabled">
											<i class="fa fa-list-alt"></i>
										</button></td>

									<td class="width_12"><span tooltip="{{data.rotationno}}"
										class="tool-tip-span"> {{data.rotationno}}</span></td>
									<td class="width_12"><span tooltip="{{data.customer}}"
										class="tool-tip-span"> {{data.customer}}</span></td>
									<td class="width_12"><span tooltip="{{data.payer}}"
										class="tool-tip-span"> {{data.payer}}</span></td>
									<!--           <td class="width_12"><span tooltip="{{data.voyage}}" -->
									<!--          class="tool-tip-span"> {{data.voyage}}</span></td> -->
									<td class="width_12"><span tooltip="{{data.chargetype}}"
										class="tool-tip-span"> {{data.chargetype}}</span></td>
									<td class="width_12"><span tooltip="{{data.tariffid"
										class="tool-tip-span"> {{data.tariffid}}</span></td>
									<td class="width_12"><span tooltip="{{data.currency}}"
										class="tool-tip-span"> {{data.currency}}</span></td>
									<td class="width_12"><span
										tooltip="{{data.exchangerate}}" class="tool-tip-span">
											{{data.exchangerate}}</span></td>

									<td class="width_12"><span
										tooltip="{{data.bcamount}}" class="tool-tip-span">
											{{data.bcamount}}</span></td>
									<td class="width_12"><span
										tooltip="{{data.tcamount}}" class="tool-tip-span">
											{{data.tcamount}}</span></td>
									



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

</div>
<script type="text/ng-template" id="findcontainerstackusage">

<div class="modal-header"> Container Details </div>
   <div class="panel-body" st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="row pl2pc pr10pc" >

     <div class="col-md-6">
      <div class="form-group">
       <div class="col-md-12">
<label class="col-md-5 control-label"><b>Rotation No.</b></label><span >{{rotation}}</span>
							
       </div>
      </div>
     </div>
     <div class="col-md-6">
     


     <div class="col-md-6">
      <div class="form-group">
       <div class="col-md-7">
       </div>
      </div>
     </div>
 </div></div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12"> 
 
  <div class="table-responsive tr-fixed">
	  <table border=1 cellspacing=0 cellpadding=0
	             bordercolor="#808080"
	             class="table table-striped table-hover dataTable no-footer booksfixed">
		     <thead class="tr-thead dataTables-Main-Head">
<tr>
<th>Sl No</th>
<th>Container No</th>
<th>Discharge Load ID</th>
<th>Discharged Date</th>
<th>Loaded Date</th>

<th>No.Of Days</th>
<th>Size</th>
<th>Full/Empty</th>

</tr>
<th>
<input st-search="slno" placeholder="Sl No" class="input-sm form-control" type="search" />
</th>		     	
<th>
<input st-search="containerno" placeholder="Container No" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="disloadid" placeholder="Discharge Load ID" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="dischargedttm" placeholder="Discharged Date" class="input-sm form-control" type="search" />

</th>
<th>
<input st-search="loaddttm" placeholder="Loaded Date" class="input-sm form-control" type="search" />

</th>
<th>
<input st-search="noofdays" placeholder="No.Of Days" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="size" placeholder="Size" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="full_empty" placeholder="Full/Empty" class="input-sm form-control" type="search" />

</th>

		     </thead>
	     
	     	<tbody class="tr-tbody" ng-repeat="container in lcontainerDetail" >
		      <tr>
    <td>{{container.slno}}</td>
		    <td>{{container.containerno}}</td>
<td>{{container.disloadid}}</td>
<td>{{container.dischargedttm}}</td>
<td>{{container.loaddttm}}</td>

<td>{{container.noofdays}}</td>
<td>{{container.size}}</td>
<td>{{container.full_empty}}</td>

		      </tr>
		    
	     	</tbody>
		    <tbody ng-repeat="bookingSummary in lBookingSummary" ng-if="lcontainerDetail.length < 0">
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

 
 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
</div>
 </script>