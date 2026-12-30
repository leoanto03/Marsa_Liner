<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
	       <form class="form-horizontal" name="profitLossSearchForm">
		        <div class="row" style="margin-right: 17%;">
						
			        	 <div class="col-sm-6 col-md-6 col-lg-6">
			        	 <input type="hidden" id="companyCode" value="${user.companyCode}">
							<fieldset>
							
							<div class="form-group">
										<label class="col-md-5 control-label"> Company
											<span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											
											<selectivity list="companyList"
												ng-model="soaadvtosupp.companyCode"
												property="soaadvtosupp.companyCode" id="company_id"
												object="company" name="company_id" validation="required"
												friendly-name="Company" form-name="soaadvtosupp"></selectivity>
										</div>
									</div>
								
							</fieldset>
						</div>
						
						 <!-- Supplier -->
					    <div class="col-sm-6 col-md-6 col-lg-6">
					        <fieldset>
					            <div class="form-group">
					              <label class="col-md-5 control-label"> Supplier
										</label>
										<div class="col-md-7">
											<selectivity list="supplierList"
												property="soaadvtosupp.supplier"
												ng-model="soaadvtosupp.supplier" id="supplier_id"
												name="supplier_id" object="supplier" validation="required"
												friendly-name="supplier" form-name="soaadvtosuppForm"></selectivity>
										</div>
					            </div>
					        </fieldset>
					    </div>
					
					    <!-- Voyage -->
					   <!--  <div class="col-sm-6 col-md-4 col-lg-4">
					        <fieldset>
					            <div class="form-group">
					                <label class="control-label col-md-5">
					                    Voyage <span style="color:red">*</span>
					                </label>
					                <div class="col-md-7">
					                    <selectivity list="voyageList" property="voyprofrep.voyage" id="voyage_id"></selectivity>
					                </div>
					            </div>
					        </fieldset>
					    </div> -->
								</div>	
								
					<!-- SECOND LINE : From & To Date -->
					<div class="row" style="margin-right: 17%;">
					
					<!-- <div class="col-sm-6 col-md-3 col-lg-6">
							<fieldset>
								<div class="form-group">
								<label for="inputPassword" class="control-label col-md-5">From Date
										</label>
										<div class="col-md-7">
												<div class="input-group input-append date" id="voyprof_fromDate">
			   									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
			   									ng-model="soaadvtosupp.fromDate" name="fromDate" id="fromDate">
												 <span class="input-group-addon add-on">
			           								<span class="glyphicon glyphicon-calendar"></span>
			       								 </span>
							     				</div>
										</div>
								</div>
								
							</fieldset>
						</div> -->

					<!-- To Date -->
					<div class="col-sm-6 col-md-3 col-lg-6 ">
						<fieldset>
							<div class="form-group">

								<label for="inputPassword" class="control-label col-md-5">As On
								</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="voyprof_toDate">
										<input type="text" class="form-control input-sm"
											placeholder="dd/mm/yyyy" ng-model="soaadvtosupp.toDate" name="toDate"
											id="toDate"> <span class="input-group-addon add-on">
											<span class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
					   
					
					</div>			


				<div class="form-actions">
		         <div class="row" style="margin-right: 2%;">
		          <div class="col-md-12">
		          <%-- <security:authorize access="hasRole('${form_code}_${view}')"> --%>
		           <!-- <button class="btn btn-success" ng-click="viewVoyProfit()" ng-disabled="pl.profitcheck"> -->
		           <button class="btn btn-success" ng-click="viewsoaadvtosupp()">
		            <i class="fa fa-search"></i>View Report
		           </button>
		           
		           <!-- <button class="btn btn-success" ng-click="viewSummary()">
		            <i class="fa fa-search"></i>View Summary
		           </button> -->
		           <%-- </security:authorize> --%>
		           <a id="soaadvtosupp" style="display: none"
										ng-href="{{ 'filePath/' + exportedFileName }}"
										download="{{ exportedFileName }}"></a>
		            <button class="btn btn-primary" ng-click="exportExcel()">
            			<i class="fa fa-search"></i>Export Excel
           				</button>
           				 <!-- <button class="btn btn-primary" ng-click="exportExcelVoyage()" ng-disabled="pl.profitexcheck">
            			<i class="fa fa-search"></i>Export Excel-Voyage
           				</button> -->
		            <button class="btn btn-info"  ng-click="formreset()" class="btn btn-success">
		            <i class="fa fa-undo"></i>Reset
		           </button> 
		          </div>
		         </div>
		        </div>
		        
		        <div class="col-xs-12" ng-if="showReportSection">


								<div class="panel panel-default panel-default-list"
									st-table="displayedCollection" st-safe-src="rowCollection" st-items-by-page="itemsByPage">
									<%--   <%@include file="/views/layout/panel-header.jsp"%> --%>
									<!-- <div class="col-md-4  p-l-0 p-r-0 pull-right">
										<input type="text" st-search=""
											class="form-control input-sm p-tb-14 bg-white rounded padder"
											placeholder="Search">
									</div> -->
									<div class="panel-body float-left padding-0">
										<div class="table-responsive ">
											<table
												class="table table-striped table-hover dataTable no-footer">
									<thead class="dataTables-Main-Head">
										<tr>
											<th style="width: 5%">Sl. No</th>
											<th class="sorting width_8" st-sort="supplierName">Supplier Name</th>
											<th class="sorting width_8" st-sort="days0to7">0 - 7</th>
											<th class="sorting width_8" st-sort="days8to15">8 - 15</th>
											<th class="sorting width_8" st-sort="days16to30">16 - 30</th>
											<th class="sorting width_8" st-sort="days31to60">31 - 60</th>
											<th class="sorting width_8" st-sort="days61to90">61 - 90</th>
											<th class="sorting width_8" st-sort="days91to120">91 - 120</th>
											<th class="sorting width_8" st-sort="days121andabove">121 & Above</th>
											<th class="sorting width_8" st-sort="unAdjusted">Un	Adjusted</th>
											<th class="sorting width_8" st-sort="totalAmount">Total	Amount</th>
											<th class="sorting width_8" st-sort="ledgerAmount">Ledger Amount</th>
											<th class="sorting width_8" st-sort="overDue">Over Due</th>
										</tr>
									</thead>
									<tbody class="dataTables-Main-Body">
										<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											ng-repeat="row in displayedCollection">

											<td>{{$index + 1}}</td>

											<td><a href="javascript:void(0)"
												ng-click="openSupplierBreakup(row)"
												style="color: #337ab7; text-decoration: underline; cursor: pointer;">
													{{row.supplier}} </a></td>

											<td class="text-right">{{row.days0to7 | number:2}}</td>
											<td class="text-right">{{row.days8to15 | number:2}}</td>
											<td class="text-right">{{row.days16to30 | number:2}}</td>
											<td class="text-right">{{row.days31to60 | number:2}}</td>
											<td class="text-right">{{row.days61to90 | number:2}}</td>
											<td class="text-right">{{row.days91to120 | number:2}}</td>
											<td class="text-right">{{row.days121andabove |
												number:2}}</td>

											<td class="text-right">{{row.unAdjusted | number:2}}</td>
											<td class="text-right">{{row.totalAmount | number:2}}</td>
											<td class="text-right">{{row.ledgerAmount | number:2}}</td>
											<td class="text-right">{{row.overDue | number:2}}</td>

										</tr>
									</tbody>
									<tfoot>
										<tr
											style="background: #2c6496; color: #fff; font-weight: bold;">
											<td colspan="2" >Total</td>
											<td class="text-right">{{totals.days0to7 | number:2}}</td>
											<td class="text-right">{{totals.days8to15 | number:2}}</td>
											<td class="text-right">{{totals.days16to30 | number:2}}</td>
											<td class="text-right">{{totals.days31to60 | number:2}}</td>
											<td class="text-right">{{totals.days61to90 | number:2}}</td>
											<td class="text-right">{{totals.days91to120 | number:2}}</td>
											<td class="text-right">{{totals.days121andabove |
												number:2}}</td>
											<td class="text-right">{{totals.unAdjusted | number:2}}</td>
											<td class="text-right">{{totals.totalAmount | number:2}}</td>
											<td class="text-right">{{totals.ledgerAmount |
												number:2}}</td>
											<td class="text-right">{{totals.overDue | number:2}}</td>
										</tr>
									</tfoot>
								</table>
										</div>
										<footer class="panel-footer panel-footer-list">
										 <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
			</form>
	    </div> <!-- /panel-body -->
	</div> <!-- /panel-default -->
	<!-- Supplier Breakup Modal -->
<!-- Supplier Breakup Modal -->
<script type="text/ng-template" id="supplierBreakupModal">
    <div class="modal-header" style="background-color:#2c6496; color:#fff; padding:10px 15px;">
        <h4 class="modal-title" style="margin:0;">
            <i class="fa fa-list"></i> Supplier Statement Of Account
            <button type="button" class="close" ng-click="closeBreakupModal()"
                    style="color:#fff; opacity:1; margin-top:-2px;">
                <span>&times;</span>
            </button>
        </h4>
    </div>

    <div class="modal-body" style="padding:15px; background-color:#f5f5f5;">

        <!-- Supplier Info Header -->
        <div style="background:#fff; border:1px solid #ddd; padding:10px 15px; margin-bottom:10px;">
            <div class="row">
                <div class="col-md-6">
                    <strong>Supplier Name : </strong> {{breakupSupplierName}}
                </div>
                <div class="col-md-6 text-right">
                    <strong>As On Date : </strong> {{breakupAsOnDate}}
                </div>
            </div>
        </div>

        <!-- Section Title -->
        <div style="background:#2c6496; color:#fff; padding:6px 10px; font-weight:bold; margin-bottom:0; display:flex; justify-content:space-between;">
            <span>SUPPLIER DETAILS</span>
            <span>As On Date : {{breakupAsOnDate}}</span>
        </div>

        <!-- Transaction Details Table -->
        <div class="table-responsive" style="margin-bottom:0; max-height:420px; overflow-y:auto;">
            <table class="table table-bordered table-condensed"
                   style="margin-bottom:0; font-size:12px; background:#fff; table-layout:fixed; width:100%;">
                <thead style="position:sticky; top:0; z-index:10;">
                    <tr style="background:#2c6496; color:#fff; text-align:center;">
                        <th colspan="3" style="text-align:center; border-right:2px solid #fff; width:45%;">INVOICE</th>
                        <th colspan="3" style="text-align:center; width:55%;">ADJUSTMENTS</th>
                    </tr>
                    <tr style="background:#2c6496; color:#fff; font-size:11px; text-align:center;">
                        <th style="width:18%;">Voucher No</th>
                        <th style="width:12%;">Date</th>
                        <th style="width:15%; border-right:2px solid #fff;">Cr </th>
                        <th style="width:18%;">Voucher No</th>
                        <th style="width:12%;">Date</th>
                        <th style="width:15%;">Dr </th>
                    </tr>
                    <tr style="background:#3a3a3a; color:#fff; text-align:center;">
                        <td colspan="6" style="padding:4px;"><strong>Transactions Details</strong></td>
                    </tr>
                </thead>
                <tbody>
                    <tr ng-repeat="line in breakupList">

                        <td style="font-size:11px;">
                            <span ng-if="line.sourceType != 'JV'">{{line.invoiceNo}}</span>
                        </td>
                        <td style="font-size:11px; text-align:center;">
                            <span ng-if="line.sourceType != 'JV'">{{line.invoiceDate}}</span>
                        </td>
                        <td class="text-right" style="border-right:2px solid #ddd; font-size:11px;"
                            ng-class="{ line.sourceType != 'JV' && line.invoiceAmt < 0}">
                            <span ng-if="line.sourceType != 'JV'">{{line.invoiceAmt | number:2}}</span>
                        </td>

                        <td style=" font-size:11px;">
                            <span ng-if="line.sourceType == 'JV'">{{line.invoiceNo}}</span>
                        </td>
                        <td style="font-size:11px; text-align:center;">
                            <span ng-if="line.sourceType == 'JV'">{{line.invoiceDate}}</span>
                        </td>
                        <td class="text-right" style="font-size:11px;"
                            ng-class="{ line.sourceType == 'JV' && line.invoiceAmt < 0}">
                            <span ng-if="line.sourceType == 'JV'">{{line.invoiceAmt | number:2}}</span>
                        </td>

                    </tr>
                </tbody>
            </table>
        </div>

        <div ng-if="breakdownList && breakdownList.length > 0" style="margin-top:4px;">
            <table class="table table-bordered table-condensed"
                   style="margin-bottom:0; font-size:12px; background:#fff; width:100%;">
                <thead>
                    <tr style="background:#2c6496; color:#fff; text-align:center; font-size:11px;">
                        <th style="text-align:center;">0-30</th>
                        <th style="text-align:center;">31-60</th>
                        <th style="text-align:center;">61-90</th>
                        <th style="text-align:center;">91-120</th>
                        <th style="text-align:center;">121-150</th>
                        <th style="text-align:center;">151 &amp;above</th>
                        <th style="text-align:center;">Un Adjusted</th>
                        <th style="text-align:center;">Total Amt</th>
                    </tr>
                </thead>
                <tbody>
                    <tr ng-repeat="b in breakdownList" class="text-right" style="font-size:12px;">
                        <td>{{b.days0to30       | number:2}}</td>
                        <td>{{b.days31to60      | number:2}}</td>
                        <td>{{b.days61to90      | number:2}}</td>
                        <td>{{b.days91to120     | number:2}}</td>
                        <td>{{b.days121to150    | number:2}}</td>
                        <td>{{b.days151andabove | number:2}}</td>
                        <td>{{b.unAdjusted      | number:2}}</td>
                        <td>{{b.totalAmount     | number:2}}</td>
                    </tr>
                </tbody>
                <tfoot>
                    <tr style="background:#f0f0f0; font-weight:bold; font-size:12px;">
                        <td colspan="7" class="text-right" style="padding-right:10px;">
                            Ledger Balance As on {{breakupAsOnDate}} 
                        </td>
                        <td class="text-right">
                            {{breakdownList[0].totalAmount | number:2}}
                        </td>
                    </tr>
                </tfoot>
            </table>
        </div>

    </div>

    <!-- Modal Footer -->
    <div class="modal-footer" style="padding:8px 15px;">
        <button class="btn btn-sm btn-default" ng-click="closeBreakupModal()">
            <i class="fa fa-times"></i> Close
        </button>
       
    </div>
</script>
   </div> <!-- /wrapper-md -->
       <style type="text/css">
        .modal-xl .modal-dialog {
            width: 90%;
            max-width: 1200px;
        }

        .modal-xl .modal-body {
            max-height: 75vh;
            overflow-y: auto;
        }

        .modal-xl .table-responsive thead th {
            position: sticky;
            top: 0;
            z-index: 5;
        }
    </style>