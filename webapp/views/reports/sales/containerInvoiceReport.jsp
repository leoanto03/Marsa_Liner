<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a>Sales & Marketing</a>
    </li>
    <li>
     <a>Reports</a>
    </li>
    <li>
     <a x-ui-sref="app.master.vessel">Invoice Vs Container</a>
    </li>
   </ol>
  </div>
  <div class="panel-body">
   <form class="form-horizontal" ng-submit="search(contInvoice)">
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <fieldset>
       <div class="form-group">
        <label class="col-md-4 control-label">Invoice Number</label>
        <div class="col-md-5">
         <div id="invoice" class="selectivity-input example-input selectivity-slot vessel_sel"></div>
         <!--  <autocomplete ng-model="contInvoice.invoice" attr-inputclass="form-control input-sm" attr-placeholder="Invoice" click-activation="true" data="invoice"
          on-type="doSomethingInvoice" on-select="doSomethingElseInvoice"></autocomplete> -->
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-12 col-lg-12">
      <fieldset>
       <div class="form-group">
        <label class="col-md-4 control-label">Container Number</label>
        <div class="col-md-5">
           <div id="container" class="selectivity-input example-input selectivity-slot vessel_sel"></div>
        <!--  <autocomplete ng-model="contInvoice.container" attr-inputclass="form-control input-sm" attr-placeholder="Container" click-activation="true" data="container"
          on-type="doSomethingContainer" on-select="doSomethingElseContainer"></autocomplete> -->
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-12 col-lg-12">
      <fieldset>
       <div class="form-group">
        <label class="col-md-4 control-label">BL Number</label>
        <div class="col-md-5">
          <div id="blnumber" class="selectivity-input example-input selectivity-slot vessel_sel"></div>
         <!-- <autocomplete ng-model="contInvoice.bl" attr-inputclass="form-control input-sm" attr-placeholder="BL" click-activation="true" data="bl" on-type="doSomethingBl"
          on-select="doSomethingElseBl"></autocomplete> -->
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-12 col-lg-12">
      <fieldset>
       <div class="form-group">
        <label class="col-md-4 control-label"></label>
        <div class="col-md-5">
         <label>
          <span style="color: red;">*please select only one criteria</span>
         </label>
        </div>
       </div>
      </fieldset>
     </div>
    </div>
     <div class="row text-center">
     <div class="row">
      <div class="col-md-12 ">
      <security:authorize access="hasRole('${form_code}_${search}')">
       <button class="btn btn-success" type="submit" tooltip="Search">
        <i class="fa fa-search"></i>
        Search
       </button>
       </security:authorize>
       <button class="btn btn-info" type="reset" class="btn btn-success" tooltip="Reset">
        <i class="fa fa-undo"></i>
        Reset
       </button>
       <security:authorize access="hasRole('${form_code}_${export}')">
       <button class="btn btn-primary" type="button" class="btn btn-success" ng-click="exportData(contInvoice)">
        <i class="fa fa-export"></i>
        Export Excel
       </button>
       </security:authorize>
       <a id="tbPdfExport" stype="display:none" href="filePath/InvoiceVsContainer.xls" download="InvoiceVsContainer.xls"></a>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a>Invoice Vs Container</a>
    </li>
   </ol>
  </div>
  <div class="panel-body " st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="widget-body no-padding ">
    <div class="table-responsive ">
     <table class="table table-striped b-t b-light table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr role="row">
        <th class="width_10" st-sort="bl_no">BL</th>
        <th class="width_10" st-sort="invoice">Invoice</th>
        <th class="width_10" st-sort="invoicedt">Invoice Date</th>
        <th class="width_20" st-sort="container_NO">Container No</th>
        <th class="width_10" st-sort="mlo">MLO</th>
        <th class="width_10" st-sort="pol">POL</th>
        <th class="width_10" st-sort="pod">POD</th>
        <th class="width_10" st-sort="contr_type">Type</th>
        <th class="width_10" st-sort="size">Size</th>
       </tr>
      </thead>
      <tbody ng-repeat="objcontainerItem in displayedCollection ">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
        <td class="width_10">
         <span tooltip="{{objcontainerItem.bl_no}}" class="tool-tip-span"> {{objcontainerItem.bl_no}}</span>
        </td>
        <td class="width_10">
         <span tooltip="{{objcontainerItem.invoice}}" class="tool-tip-span"> {{objcontainerItem.invoice}}</span>
        </td>
        <td class="width_10">
         <span tooltip="{{objcontainerItem.invoicedt}}" class="tool-tip-span"> {{objcontainerItem.invoicedt}}</span>
        </td>
        <td class="width_20">
         <span tooltip="{{objcontainerItem.container_NO}}" class="tool-tip-span"> {{objcontainerItem.container_NO}}</span>
        </td>
        <td class="width_10">
         <span tooltip="{{objcontainerItem.mloName}}" class="tool-tip-span"> {{objcontainerItem.mlo}}</span>
        </td>
        <td class="width_10">
         <span tooltip="{{objcontainerItem.pol}}" class="tool-tip-span">{{objcontainerItem.pol}}</span>
        </td>
        <td class="width_10">
         <span tooltip="{{objcontainerItem.pod}}" class="tool-tip-span">{{objcontainerItem.pod}}</span>
        </td>
        <td class="width_10">
         <span tooltip="{{objcontainerItem.contr_type}}" class="tool-tip-span">{{objcontainerItem.contr_type}}</span>
        </td>
        <td class="width_10">
         <span tooltip="{{objcontainerItem.size}}" class="tool-tip-span">{{objcontainerItem.size}}</span>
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
