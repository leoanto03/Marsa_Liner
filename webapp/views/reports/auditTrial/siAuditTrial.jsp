<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a>Finance</a>
    </li>
    <li>
     <a>Reports</a>
    </li>
    <li>
     <a x-ui-sref="app.master.vessel">Audit Trial</a>
    </li>
    <li>
     <a x-ui-sref="app.master.vessel">Invoice Audit Trial</a>
    </li>
   </ol>
  </div>
  <div class="panel-body">
   <form class="form-horizontal">
    <div class="row book-widget-row">
    <div class="col-sm-12 col-md-2 col-lg-2"></div>
    <div class="col-sm-12 col-md-5 col-lg-7">
      <fieldset>
       <div class="form-group">
        <label class="col-md-4 control-label">Employee Name</label>
        <div class="col-md-5">
             <selectivity list="customerList" property="invoice.customerCode" id="emp_id"></selectivity>
          
       
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">From Date</label>
        <div class="col-md-5">
         <ng-bs3-datepicker data-ng-model="invoice.fromDate" date-format="DD/MM/YYYY" id="sch_start_date"
        />
        </div>
       </div>
       
       <div class="form-group">
        <label class="col-md-4 control-label">To Date</label>
        <div class="col-md-5">
         <ng-bs3-datepicker data-ng-model="invoice.toDate" date-format="DD/MM/YYYY" id="sch_start_date"
        />
        </div>
       </div>
      </fieldset>
     </div>
    </div>
    <div class="">
     <div class="row"><div class="col-md-4 "></div>
      <div class="col-md-4 ">
     <%--  <security:authorize access="hasRole('${form_code}_${search}')"> --%>
       <button class="btn btn-success" type="button" ng-click="search()" tooltip="Search">
        <i class="fa fa-search"></i>
        Search
       </button>
       <%-- </security:authorize> --%>
       <%-- <security:authorize access="hasRole('${form_code}_${export}')"> --%>
       <button class="btn btn-primary" type="button" class="btn btn-success" ng-click="exportData(contInvoice)">
        <i class="fa fa-export"></i>
        Export Excel
       </button>
       <%-- </security:authorize> --%>
       <a id="tbPdfExport" stype="display:none" href="assets/excelDocument/SIAuditTrial.xls" download="SIAuditTrial.xls"></a>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
 <!--  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a>SI Audit Trial</a>
    </li>
   </ol>
  </div> -->
  <div class="panel-body " st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="widget-body no-padding ">
    <div class="table-responsive ">
     <table class="table table-striped b-t b-light table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr role="row">
        <th class="width_10" st-sort="bl_no">Invoice No</th>
        <th class="width_10" st-sort="invoice">Invoice Date</th>
         <th class="width_15" st-sort="size">Payer</th>
        <th class="width_10" st-sort="invoicedt">Vessel</th>
        <th class="width_10" st-sort="container_NO">Voyage</th>
        <th class="width_7" st-sort="mlo">POL</th>
        <th class="width_7" st-sort="pol">POD</th>
        <th class="width_10" st-sort="pod">QUOTATION</th>
        <th class="width_10" st-sort="contr_type">SAILING DATE</th>
         <th class="width_20" st-sort="contr_type">CREATED BY</th>
          <th class="width_15" st-sort="contr_type">CREATED DATE</th>
       
       </tr>
      </thead>
      <tbody ng-repeat="objIvoice in displayedCollection ">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
        <td class="width_10">
         <span tooltip="{{objIvoice.bl_no}}" class="tool-tip-span"> {{objIvoice.invoiceNo}}</span>
        </td>
        <td class="width_10">
         <span tooltip="{{objIvoice.invoice}}" class="tool-tip-span"> {{objIvoice.invoiceDate}}</span>
        </td>
        <td class="width_15">
         <span tooltip="{{objIvoice.invoicedt}}" class="tool-tip-span"> {{objIvoice.payerName}}</span>
        </td>
        <td class="width_10">
         <span tooltip="{{objIvoice.container_NO}}" class="tool-tip-span"> {{objIvoice.vessel}}</span>
        </td>
        <td class="width_10">
         <span tooltip="{{objIvoice.mloName}}" class="tool-tip-span"> {{objIvoice.voyage}}</span>
        </td>
        <td class="width_7">
         <span tooltip="{{objIvoice.pol}}" class="tool-tip-span">{{objIvoice.pol}}</span>
        </td>
        <td class="width_7">
         <span tooltip="{{objIvoice.pod}}" class="tool-tip-span">{{objIvoice.pod}}</span>
        </td>
        <td class="width_10">
         <span tooltip="{{objIvoice.contr_type}}" class="tool-tip-span">{{objIvoice.quotationNo}}</span>
        </td>
        <td class="width_10">
         <span tooltip="{{objIvoice.size}}" class="tool-tip-span">{{objIvoice.sailingDate}}</span>
        </td>
        <td class="width_20">
         <span tooltip="{{objIvoice.size}}" class="tool-tip-span">{{objIvoice.createdName}}</span>
        </td>
        <td class="width_15">
         <span tooltip="{{objIvoice.size}}" class="tool-tip-span">{{objIvoice.createdDate}}</span>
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
 </article>
</div>
</section>
</div>
</div>
