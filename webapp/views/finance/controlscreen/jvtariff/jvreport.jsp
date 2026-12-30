
<style>
.ngdialog-overlay {
	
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
		<div class="panel-body">
			<form class="form-horizontal" novalidate name="jvreportform">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">Voyage</label>
								<div class="col-md-8">
									<!-- <multiselectivity list="voyageList" property="jvtariff.voyage" id="voyage_id" ng-model="jvtariff.voyage"  ></multiselectivity>
          -->
									<div id="voyage_id"></div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">POL</label>
								<div class="col-md-8">
									<selectivity list="portList" property="jvtariff.pol"
										id="pol_id" ng-model="jvtariff.pol" name="pol_id"
										friendly-name="POL" form-name="jvreportform"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">CUSTOMER</label>
								<div class="col-md-8">
									<selectivity list="customerList" property="jvtariff.customer"
										id="mlo_id" ng-model="jvtariff.customer" name="mlo_id"
										friendly-name="CUSTOMER" form-name="jvreportform"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">Jv Type</label>
								<div class="col-md-8">
									<selectivity list="jvPartnerList" property="jvtariff.jvtype"
										id="jvtype_id" ng-model="jvtariff.jvtype" name="jvtype_id"
										friendly-name="JV TYPE" form-name="jvreportform"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">POD</label>
								<div class="col-md-8">
									<selectivity list="portList" property="jvtariff.pod"
										id="pod_id" ng-model="jvtariff.pod" name="pod_id"
										friendly-name="POD" form-name="jvreportform"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">SLOT</label>
								<div class="col-md-8">
									<selectivity list="slotList" property="jvtariff.slot"
										id="slotac_id" ng-model="jvtariff.slot" name="slotac_id"
										friendly-name="slot" form-name="jvreportform"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">VALID FROM</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="validFromDate">
										<input type="text" class="form-control input-sm"
											name="validFrom" id="validFrom" ng-model="jvtariff.validFrom"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">VALID TO</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="validToDate">
										<input type="text" class="form-control input-sm"
											name="validTo" id="validTo" ng-model="jvtariff.validTo"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
							<%-- 	<security:authorize access="hasRole('${form_code}_${search}')"> --%>
							<button class="btn btn-success" type="button" tooltip="Search"
								ng-click="onSearch(jvreportform)">
								<i class="fa fa-search"></i> Search
							</button>
							<%-- </security:authorize> --%>
							<button type="button" ng-click="reset()" class="btn btn-info"
								tooltip="Reset">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button type="button" class="btn btn-primary" ng-click="excel()">Export
								Excel</button>
								
								<button type="button" class="btn btn-primary" ng-click="excelRev()">JV REPORT WITH BILLED REV</button>

							<button type="button" class="btn btn-primary"
								ng-click="allocateRev()">Allocate Revenue</button>
						</div>
					</div>
				</div>
			</form>
			<div class="table-responsive" st-table="displayedCollection"
				st-safe-src="reportData">
				<table
					class="table table-striped table-bordered table-hover dataTable no-footer"
					width="100%" role="grid">
					<thead class="dataTables-Main-Head">
						<tr class="active">
							<th class="sorting width_20" st-sort="jvtypeName">JV TYPE</th>
							<th class="sorting width_20" st-sort="sector">SECTOR</th>
							<th class="sorting width_20" st-sort="voyage">VOYAGE</th>
							<th class="sorting width_20" st-sort="pol">POL</th>
							<th class="sorting width_20" st-sort="pod">POD</th>
							<th class="sorting width_20" st-sort="sailingdate">SAILING
								DATE</th>
							<th class="sorting width_20" st-sort="customer">CUSTOMER</th>
							<th class="sorting width_20" st-sort="slot">SLOT</th>
							<th class="sorting width_20" st-sort="r20qty">R20</th>
							<th class="sorting width_20" st-sort="r40qty">R40</th>
							<th class="sorting width_20" st-sort="di20qty">DI20</th>
							<th class="sorting width_20" st-sort="di40qty">DI40</th>
							<th class="sorting width_20" st-sort="ri20qty">RI20</th>
							<th class="sorting width_20" st-sort="ri40qty">RI40</th>
							<th class="sorting width_20" st-sort="totalempty20">TOTAL
								EMPTY 20</th>
							<th class="sorting width_20" st-sort="totalempty40">TOTAL
								EMPTY 40</th>
							<th class="sorting width_20" st-sort="totalladen20">TOTAL
								LADEN 20</th>
							<th class="sorting width_20" st-sort="totalladen40">TOTAL
								LADEN 40</th>
							<th class="sorting width_20" st-sort="totalteus">TOTAL TEUS</th>
							<th class="sorting width_20" st-sort="slotloss">Slot Loss</th>
							<th class="sorting width_20" st-sort="m20rate">OFM20</th>
							<th class="sorting width_20" st-sort="m40rate">OFM40</th>
							<th class="sorting width_20" st-sort="d20rate">OFD20</th>
							<th class="sorting width_20" st-sort="d40rate">OFD40</th>
							<th class="sorting width_20" st-sort="r20rate">R20</th>
							<th class="sorting width_20" st-sort="r40rate">R40</th>
							<th class="sorting width_20" st-sort="imco20rate">I20</th>
							<th class="sorting width_20" st-sort="imco40rate">I40</th>
							<th class="sorting width_20" st-sort="oog20rate">OOG20</th>
							<th class="sorting width_20" st-sort="oog40rate">OOG40</th>
							<th class="sorting width_20" st-sort="revenue">TOTAL REVENUE</th>
							<th class="sorting width_20" st-sort="remarks">Remarks</th>
							<th class="sorting width_20" st-sort="category">Cust Cate</th>
							<th class="sorting width_20" st-sort="jvtariff">JV TARIFF NO</th>
						</tr>
					</thead>
					<tr ng-repeat="objTranslationItem in displayedCollection">
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.jvtypeName}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.sector}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.voyage}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.pol}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.pod}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.sailingdate}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.customer}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.slot}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.r20qty}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.r40qty}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.di20qty}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.di40qty}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.ri20qty}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.ri40qty}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.totalempty20}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.totalempty40}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.totalladen20}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.totalladen40}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.totalteus}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.slotloss}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.m20rate}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.m40rate}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.d20rate}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.d40rate}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.r20rate}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.r40rate}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.imco20}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.imco40}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.oog20rate}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.oog40rate}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.revenue}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.remarks}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.category}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.jvtariff}}</span>
						</td>
					</tr>
				</table>
				<footer class="panel-footer">
					 <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
			</div>
		</div>
	</div>
</div>

<script type="text/ng-template" id="jvrevenueallocation">  
 <div class="modal-header">
                <button type="button" class="close" 
                   data-dismiss="modal">
                       <span aria-hidden="true">&times;</span>
                       <span class="sr-only">Close</span>
                </button>
                <h4 class="modal-title" id="myModalLabel">
                    
JV REVENUE ALLOCATION
                </h4>
            </div>
            
 


            <div class="modal-body">
        
                <form class="form-horizontal" role="form">
                <div ng-repeat="list in data">
                  <div class="form-group">
                    <label  class="col-sm-2 control-label"
                              for="inputEmail3">JV DATE</label>
                    <div class="col-sm-4">
 

  <div class="input-group input-append date" id="datetimepicker1">
          <input type="text" class="form-control input-sm" name="dataOfIssue" id="dataOfIssue" ng-model="list.dataOfIssue" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
                  </div><br><br>
                   <table class="table table-striped table-bordered table-hover dataTable no-footer">
                   <tr>
                   <th>Account Head</th>
 					<th>Account Head Name</th>
                    <th>Debit</th>
                     <th>Credit</th>
                   </tr>
                    <tr ng-repeat="tables in list.tables"> 
                   <td>{{tables.accountCode}}</td>
 				<td ng-if ="tables.accountCode=='20010004'">JV PARTNER ACCOUNT</td>
				<td ng-if ="tables.accountCode=='40000017'">JV FREIGHT INCOME</td>
                   <td>{{tables.bcDebitAmount|checkfunction}}</td>
                    <td>{{tables.bcCreditAmount|checkfunction}}</td> 
 

                   </tr>
                   
                   </table>
                   </div>
                 </form>
          
            </div>
            
         
            <div class="modal-footer">
                  <button class="btn btn-primary" ng-click="confirm()">JV POST</button>
             
            </div>
        </div>


  </script>
