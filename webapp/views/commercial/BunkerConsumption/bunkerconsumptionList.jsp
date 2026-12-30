


<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <%-- form_code is injected by Spring's view layer for screens registered in
         form_master_new (this screen is F3879). It backs the role-based
         <security:authorize ...> guards on the Export / Print buttons below.
         Hidden input mirrors the convention used by voyageCosting.jsp etc. --%>
    <input type="hidden" value="${form_code}" id="form_code_id">
    <div class="panel panel-default">
        <div class="panel-heading font-bold" style="background-color: #fff;">Bunker Consumption Report</div>
        
        <div class="panel-body">
            <form class="form-horizontal" name="bunkerReportForm">
                <div class="row">
                    <!-- Company -->
                    <!-- <div class="col-md-5">
                        <div class="form-group">
                            <label class="col-md-4 control-label font-bold">Company</label>
                            <div class="col-md-8">
                                <input type="text" class="form-control input-sm" value="MARSALINER OCEAN SHIPPING LLC" readonly>
                            </div>
                        </div>
                    </div>
 -->
 <!-- Company Dropdown -->
<div class="col-md-5">
    <div class="form-group">
        <label class="col-md-4 control-label font-bold">Company</label>
        <div class="col-md-8">
            <selectivity list="companyList" property="bunker.company" id="company" 
                ng-model="bunker.company" friendly-name="Company" 
                form-name="bunkerReportForm"></selectivity>
        </div>
    </div>
</div>
                    <!-- Vessel (Using selectivity with dedicated list) -->
                    <div class="col-md-5">
                        <div class="form-group">
                            <label class="col-md-4 control-label font-bold">Vessel</label>
                            <div class="col-md-8">
                                <selectivity list="vesselList" property="bunker.vessel" id="vessel" 
                                    ng-model="bunker.vessel" friendly-name="Vessel" form-name="bunkerReportForm"></selectivity>
                            </div>
                        </div>
                    </div>
                </div>
                
                <!-- Date From & To -->
<div class="row m-t-sm">
    <div class="col-md-5">
        <div class="form-group">
            <label class="col-md-4 control-label font-bold">Transaction Date From</label>
            <div class="col-md-8">
                <div class="input-group input-append date" id="fromDate">
                    <input type="text" class="form-control input-sm" name="fromDate" id="txtFromDate"
                        ng-model="bunker.fromDate" placeholder='dd/mm/yyyy' /> 
                    <span class="input-group-addon add-on"> 
                        <span class="glyphicon glyphicon-calendar"></span>
                    </span>
                </div>
            </div>
        </div>
    </div>
    <div class="col-md-5">
        <div class="form-group">
            <label class="col-md-4 control-label font-bold">To</label>
            <div class="col-md-8">
                <div class="input-group input-append date" id="toDate">
                    <input type="text" class="form-control input-sm" name="toDate" id="txtToDate"
                        ng-model="bunker.toDate" placeholder='dd/mm/yyyy' /> 
                    <span class="input-group-addon add-on"> 
                        <span class="glyphicon glyphicon-calendar"></span>
                    </span>
                </div>
            </div>
        </div>
    </div>
</div>

               
                <div class="row">
                    <div class="col-md-12 text-center m-t-md">
                        <button class="btn btn-sm btn-success" type="button" ng-click="getList()">
                            <i class="fa fa-search"></i> Search
                        </button>
                    </div>
                </div>
            </form>
        </div>

        <!-- Table Responsive Section -->
        <div class="panel-body padding-0">
            <div class="table-responsive">
                <table class="table table-striped table-bordered table-hover text-xs" style="width:100%">
                    <thead style="background-color: #2c3e50; color: white;">
                        <tr>
                            <th rowspan="2" class="text-center align-middle">Sl.No</th>
                            <th rowspan="2" class="text-center align-middle">VESSEL</th>
                            <th rowspan="2" class="text-center align-middle">VOYAGE</th>
                            <th rowspan="2" class="text-center align-middle">DATE</th>
                            <th rowspan="2" class="text-center align-middle">Time</th>
                            <th rowspan="2" class="text-center align-middle">TYPE</th>
                            <th colspan="4" class="text-center">SUPPLY</th>
                            <th colspan="2" class="text-center">CONSUMPTION</th>
                            <th colspan="2" class="text-center">BALANCE</th>
                            <th rowspan="2" class="text-center align-middle">Expense Voucher</th>
                            <th rowspan="2" class="text-center align-middle">PINV</th>
                        </tr>
                        <tr>
                            <th class="text-center">FO</th>
                            <th class="text-center">RATE</th>
                            <th class="text-center">GO</th>
                            <th class="text-center">RATE</th>
                            <th class="text-center">FO</th>
                            <th class="text-center">GO</th>
                            <th class="text-center">FO</th>
                            <th class="text-center">GO</th>
                        </tr>
                    </thead>
                    <tbody st-table="displayedCollection" st-safe-src="rowCollection">
                        <!-- Opening Balance Row (Hardcoded Header Example) -->
                        <!-- Opening Balance Row -->
<!-- Opening Balance Row -->
<tr class="font-bold bg-light" ng-if="rowCollection.length > 0">
    
    <td colspan="6" class="text-right">Opening Balance As On {{openingDateValue}}</td>
    
    
    <td></td><td></td><td></td><td></td>
    <td></td><td></td>
    
    
    <td class="text-right">{{openingFoValue | number:2}}</td>
    <td class="text-right">{{openingDoValue | number:2}}</td>

    <!-- Expense Voucher + PINV columns -->
    <td></td>
    <td></td>
</tr>
                        <!--
                          Data Rows.
                          SUPPLY rows fill the SUPPLY columns + balance after supply.
                          CONSUMPTION rows fill the CONSUMPTION columns + closing balance.
                          The opposite group's cells are blanked to match the consolidated
                          layout in the user-provided reference screenshot.
                        -->
                        <tr ng-repeat="item in displayedCollection">
                            <td class="text-center">{{$index + 1}}</td>
                            <td>{{item.vesselName}}</td>
                            <td>
                                <a href="" class="link-clickable"
                                   ng-click="openVoyageDetail(item.voyage)"
                                   title="View port-wise arrival / departure">{{item.voyage}}</a>
                            </td>
                            <td>{{item.date}}</td>
                            <td>{{item.time}}</td>
                            <td>{{item.type}}</td>
                            <td class="text-right">{{item.type === 'BUNKER SUPPLY' ? (item.supplyFo | number:2) : ''}}</td>
                            <td class="text-right">{{item.type === 'BUNKER SUPPLY' ? (item.supplyRateFo | number:2) : ''}}</td>
                            <td class="text-right">{{item.type === 'BUNKER SUPPLY' ? (item.supplyDo | number:2) : ''}}</td>
                            <td class="text-right">{{item.type === 'BUNKER SUPPLY' ? (item.supplyRateDo | number:2) : ''}}</td>
                            <td class="text-right">{{item.type === 'BUNKER CONSUMPTION' ? (item.consFo | number:2) : ''}}</td>
                            <td class="text-right">{{item.type === 'BUNKER CONSUMPTION' ? (item.consDo | number:2) : ''}}</td>
                            <td class="text-right">{{item.balanceFo | number:2}}</td>
                            <td class="text-right">{{item.balanceDo | number:2}}</td>
                            <td>
                                <%--
                                  Expense Voucher can hold one JV or two
                                  ("FO_JV / GO_JV") - jvList() splits on
                                  "/" so each JV gets its own click target
                                  that opens the standard JV print popup.
                                --%>
                                <span ng-repeat="jv in jvList(item.expenseVoucher) track by $index">
                                    <a href="" class="link-clickable"
                                       ng-click="printJournalVoucher(jv)"
                                       title="Print JV {{jv}}">{{jv}}</a><span
                                        ng-if="!$last"> / </span>
                                </span>
                            </td>
                            <td>
                                <%--
                                  PINV (purchase invoice no) from
                                  po_bunker_supplied. Only populated on
                                  SUPPLY rows. Click opens the purchase
                                  invoice print popup, same window
                                  conventions as the JV print above.
                                --%>
                                <a href="" class="link-clickable"
                                   ng-if="item.pinv"
                                   ng-click="printPurchaseInvoice(item.pinv)"
                                   title="Print PINV {{item.pinv}}">{{item.pinv}}</a>
                            </td>
                        </tr>
                        <!-- Empty Row if no data -->
                        <tr ng-if="rowCollection.length == 0">
                            <td colspan="16" class="text-center">No Records Found</td>
                        </tr>
                    </tbody>
                   
<tfoot class="font-bold" style="background-color: #f5f5f5;">
    <tr>
        <td colspan="6" class="text-right">TOTAL</td>
        
        <!-- Supply FO Total -->
        <td class="text-right">{{totalSupplyFo | number:2}}</td>
        <td></td> 
        
        <!-- Supply GO Total -->
        <td class="text-right">{{totalSupplyDo | number:2}}</td>
        <td></td> 
        
        <!-- Consumption FO Total -->
        <td class="text-right">{{totalConsFo | number:2}}</td>
        
        <!-- Consumption GO Total -->
        <td class="text-right">{{totalConsDo | number:2}}</td>
        
        
        <td class="text-right">{{rowCollection[rowCollection.length - 1].balanceFo | number:2}}</td>
        <td class="text-right">{{rowCollection[rowCollection.length - 1].balanceDo | number:2}}</td>
        <td></td>
        <td></td>
    </tr>
</tfoot>
               
               
                </table>
            </div>
        </div>

        <%-- Footer Actions.
             Buttons are wrapped in security:authorize so they only
             render for users granted the matching property on this form
             (F3879). Property aliases come from user_rights_form.properties:
                 export -> EX
                 print  -> P
             (Using JSP comment, not HTML comment, so the JSP parser
             ignores the example tag-name text below.) --%>
        <div class="panel-footer text-center bg-white">
            <security:authorize access="hasRole('${form_code}_${export}')">
                <button class="btn btn-sm" style="background-color: #9370db; color: white;" ng-click="exportExcel()">Excel</button>
            </security:authorize>
            <security:authorize access="hasRole('${form_code}_${print}')">
                <button class="btn btn-sm btn-info" ng-click="printReport()">Print</button>
            </security:authorize>
            <%-- PDF button hidden: same flow as Print (both open the browser
                 print dialog where the user can pick "Save as PDF").
                 Re-enable if a hard-formatted PDF download is needed later.
            <button class="btn btn-sm btn-danger" ng-click="exportPdf()">PDF</button>
            --%>
        </div>
    </div>
</div>

<style>
    .text-xs { font-size: 11px; }
    .align-middle { vertical-align: middle !important; }
    .padding-0 { padding: 0 !important; }
    .table thead th { font-weight: normal; }

    /*
       Visual affordance for clickable cells (Voyage, JV, PINV).
       Without this, the table inherits a darker text colour from the
       Bootstrap table styles and the anchors look like plain text -
       users were missing that they're clickable. Underline + blue
       colour signal the link clearly at a glance, no hover needed.
       Scoped to this screen only (style tag local to this JSP).
    */
    a.link-clickable {
        color: #2980b9;
        text-decoration: underline;
        cursor: pointer;
    }
    a.link-clickable:hover,
    a.link-clickable:focus {
        color: #1f6391;
        text-decoration: underline;
    }
</style>