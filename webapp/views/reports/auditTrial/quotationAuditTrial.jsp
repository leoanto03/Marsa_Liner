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
     <a x-ui-sref="app.master.vessel">Audit Trail</a>
    </li>
    <li>
     <a x-ui-sref="app.master.vessel">Quotation Audit Trail</a>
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
            <!--  <selectivity list="customerList" property="quotation.customerCode" id="emp_id"></selectivity> -->
          <select ng-model="employee" multiple="multiple"
              id="employee"  name="employee" ng-options="option.id as option.text for option in customerList"
              >
         </select>
       
        </div>
       </div>
    
       <div class="form-group">
        <label class="col-md-4 control-label">From Date</label>
        <div class="col-md-5">
         <ng-bs3-datepicker data-ng-model="quotation.fromDate" date-format="DD/MM/YYYY" id="sch_start_date"
        />
        </div>
       </div>
       
       <div class="form-group">
        <label class="col-md-4 control-label">To Date</label>
        <div class="col-md-5">
         <ng-bs3-datepicker data-ng-model="quotation.toDate" date-format="DD/MM/YYYY" id="sch_start_date"
        />
        </div>
       </div>
       
        <div class="form-group">
        <label class="col-md-4 control-label">Type</label>
        <div class="col-md-6" style="margin-top:5px;">
         <div class="radio radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="quotation.type" value="C"
            name="intercompgroup" checked="checked">
           <i></i>
           Created By
          </label>
         </div>
         <div class="radio  radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="quotation.type" value="M"
            name="intercompgroup">
           <i></i>
           Modified By
          </label>
         </div>
            <div class="radio  radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="quotation.type" value="V"
            name="intercompgroup">
           <i></i>
           Verified By
          </label>
         </div>
         <div class="radio  radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="quotation.type" value="B"
            name="intercompgroup" >
           <i></i>
           ALL
          </label>
         </div>
         
          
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
       <a id="tbPdfExport" stype="display:none" href="assets/excelDocument/quotationAuditTrial.xls" download="quotationAuditTrial.xls"></a>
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
     <a>Quotation Audit Trial</a>
    </li>
   </ol>
  </div> -->
  <div class="panel-body " st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="widget-body no-padding ">
    <div class="table-responsive ">
     <table class="table table-striped b-t b-light table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr role="row">
        <th class="width_10" st-sort="quotationNo">Quotation No</th>
        <th class="width_20" st-sort="quotationDate">Quotation Date</th>
        <th class="width_20" st-sort="createdDate">Created Date</th>
        <th class="width_10" st-sort="createdName">Created By</th>
        <th class="width_10" st-sort="modifiedName">Modified By</th>
        <th class="width_20" st-sort="modifiedDate">Modified Date</th>
        <th class="width_10" st-sort="verifiedName">Verified By</th>
        <th class="width_20" st-sort="verifiedDate">Verified Date</th>
        <th class="width_10" st-sort="pol">POL</th>
        <th class="width_10" st-sort="pod">POD</th>
        <th class="width_10" st-sort="customerName">Customer</th>
       </tr>
      </thead>
      <tbody ng-repeat="objQuotation in displayedCollection ">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
        <td class="width_10">
         <span tooltip="{{objQuotation.quotationNo}}" class="tool-tip-span"> {{objQuotation.quotationNo}}</span>
        </td>
        <td class="width_20">
         <span tooltip="{{objQuotation.quotationDate}}" class="tool-tip-span"> {{objQuotation.quotationDate}}</span>
        </td>
        <td class="width_30">
         <span tooltip="{{objQuotation.createdDate}}" class="tool-tip-span"> {{objQuotation.createdDate}}</span>
        </td>
        <td class="width_10">
         <span tooltip="{{objQuotation.createdName}}" class="tool-tip-span"> {{objQuotation.createdName}}</span>
        </td>
        <td class="width_10">
         <span tooltip="{{objQuotation.modifiedName}}" class="tool-tip-span"> {{objQuotation.modifiedName}}</span>
        </td>
        <td class="width_20">
         <span tooltip="{{objQuotation.modifiedDate}}" class="tool-tip-span">{{objQuotation.modifiedDate}}</span>
        </td>
        <td class="width_10">
         <span tooltip="{{objQuotation.verifiedName}}" class="tool-tip-span"> {{objQuotation.verifiedName}}</span>
        </td>
        <td class="width_20">
         <span tooltip="{{objQuotation.verifiedDate}}" class="tool-tip-span">{{objQuotation.verifiedDate}}</span>
        </td>
        <td class="width_10">
         <span tooltip="{{objQuotation.pol}}" class="tool-tip-span">{{objQuotation.pol}}</span>
        </td>
        <td class="width_10">
         <span tooltip="{{objQuotation.pod}}" class="tool-tip-span">{{objQuotation.pod}}</span>
        </td>
        <td class="width_10">
         <span tooltip="{{objQuotation.customerName}}" class="tool-tip-span">{{objQuotation.customerName}}</span>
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
