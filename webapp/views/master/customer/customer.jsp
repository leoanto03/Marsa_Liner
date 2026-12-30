<!-- MAIN CONTENT -->
<div id="content">
 <!-- widget grid -->
 <section widget-grid id="widget-grid">
  <div class="row">
   <article class="col-sm-12">
    <div jarvis-widget id="standard-datatable-widget" data-widget-color="sttropaz">
     <header role="heading">
      <span class="widget-icon">
       <i class="fa fa-table"></i>
      </span>
      <h2>Customer Report</h2>
     </header>
     <!-- widget div-->
     <div role="content">
      <!-- end widget edit box -->
      <div class="widget-body no-padding">
       <div id="dt_basic_wrapper" class="dataTables_wrapper form-inline no-footer">
        <div class="dataTables_wrapper form-inline dt-bootstrap no-footer ui-jqgrid" st-table="displayedCollection" st-safe-src="rowCollection">
         <div class="dt-toolbar" data-smart-include="views/layout/toolbar-header.tpl"></div>
         <tabset Customer="true"> <tab heading="Customer Info" st-table="displayedCollection" st-safe-src="rowCollection">
         <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info"
          style="width: 100%;">
          <thead>
           <tr role="row">
            <th data-hide="phone" class="sorting_asc" tabindex="0" aria-controls="dt_basic" rowspan="1" colspan="1" aria-sort="ascending"
             aria-label="ID: activate to sort column ascending" style="width: 139px;" st-sort="master">CODE</th>
            <th data-class="expand" class="sorting" tabindex="0" aria-controls="dt_basic" rowspan="1" colspan="1" aria-label=" Name: activate to sort column ascending"
             style="width: 199px;" st-sort="view">
             <i class="fa fa-fw fa-user text-muted hidden-md hidden-sm hidden-xs"></i>
             NAME
            </th>
            <th data-class="expand" class="sorting" tabindex="0" aria-controls="dt_basic" rowspan="1" colspan="1" aria-label=" Name: activate to sort column ascending"
             style="width: 199px;" st-sort="view">
             <i class="fa fa-fw fa-user text-muted hidden-md hidden-sm hidden-xs"></i>
             ADDRESS
            </th>
            <th class="width_5">Action</th>
           </tr>
           <tr>
            <th>
             <input st-search="mlocode" placeholder="mlocode" class="input-sm form-control" type="search" />
            </th>
            <th>
             <input st-search="mloname" placeholder="mloname" class="input-sm form-control" type="search" />
            </th>
            <th>
             <input st-search="mloaddress" placeholder="mloaddress" class="input-sm form-control" type="search" />
            </th>
            <th></th>
           </tr>
           <!--   <th data-hide="phone,tablet" class="sorting" tabindex="0" aria-controls="dt_basic" rowspan="1" colspan="1"
           aria-label="City: activate to sort column ascending" style="width: 210px;">ACTION</th> -->
          </thead>
          <tbody ng-repeat="objTranslationItem in displayedCollection">
           <tr>
            <td>{{objTranslationItem.mlocode}}</td>
            <td>{{objTranslationItem.mloname}}</td>
            <td>{{objTranslationItem.mloaddress}}</td>
            <td class="td-actions text-center">
             <span class="edit-button  paddling-right-5" data-ng-click="setEditId(objTranslationItem,objTranslationItem.standardCodeId)" id="editRowBtn{{objTranslationItem.standardCodeId}}"
              tooltip="Edit Row">
              <i class="fa fa-pencil"></i>
             </span>
             <span class="delete-button" data-ng-click="deleteRow(objTranslationItem.codeStandardId,$index)" tooltip="Delete Row">
              <i class="fa fa-trash-o"></i>
             </span>
            </td>
           </tr>
          </tbody>
         </table>
         </tab> <tab heading="Port Performance">
         <div st-table="displayedCollection1" st-safe-src="rowCollection1">
          <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info"
           style="width: 100%;">
           <thead>
            <tr role="row">
             <th data-hide="phone" class="sorting_asc" tabindex="0" aria-controls="dt_basic" rowspan="1" colspan="1" aria-sort="ascending"
              aria-label="ID: activate to sort column ascending" style="width: 39px;" st-sort="eachport">PORT ID</th>
             <th data-class="expand" class="sorting" tabindex="0" aria-controls="dt_basic" rowspan="1" colspan="1" aria-label=" Name: activate to sort column ascending"
              style="width: 99px;" st-sort="totalfees">
              <i class="fa fa-fw fa-user text-muted hidden-md hidden-sm hidden-xs"></i>
              PORT
             </th>
             <th data-class="expnd" class="sorting" tabindex="0" aria-controls="dt_basic" rowspan="1" colspan="1" aria-label=" Name: activate to sort column ascending"
              style="width: 99px;" st-sort="rate">
              <i class="fa fa-fw fa-user text-muted hidden-md hidden-sm hidden-xs"></i>
              RATE
             </th>
             <th class="width_5">Action</th>
             <!--  <th data-hide="phone,tablet" class="sorting" tabindex="0" aria-controls="dt_basic" rowspan="1" colspan="1"
            aria-label="City: activate to sort column ascending" style="width: 20px;">ACTION</th> -->
            </tr>
            <tr>
             <th>
              <input st-search="tariffcode" placeholder="tariffcode" class="input-sm form-control" type="search" />
             </th>
             <th>
              <input st-search="portcode" placeholder="portcode" class="input-sm form-control" type="search" />
             </th>
             <th>
              <input st-search="amount" placeholder="amount" class="input-sm form-control" type="search" />
             </th>
             <th></th>
            </tr>
           </thead>
           <tbody ng-repeat="objItem in displayedCollection2">
            <tr>
             <td>{{objItem.tariffcode}}</td>
             <td>{{objItem.portcode}}</td>
             <td>{{objItem.amount}}</td>
             <td class="td-actions">
              <span class="edit-button" data-ng-click="setEditId(objTranslationItem,objTranslationItem.standardCodeId)" id="editRowBtn{{objTranslationItem.standardCodeId}}"
               tooltip="Edit Row">
               <i class="fa fa-pencil"></i>
              </span>
              <span class="delete-button" data-ng-click="deleteRow(objTranslationItem.codeStandardId,$index)" tooltip="Delete Row">
               <i class="fa fa-trash-o"></i>
              </span>
             </td>
            </tr>
           </tbody>
          </table>
         </div>
         </tab> <tab heading="Loadings">
         <div st-table="displayedCollection2" st-safe-src="rowCollection2">
          <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info"
           style="width: 100%;">
           <thead>
            <tr role="row">
             <th data-hide="phone" class="sorting_asc" tabindex="0" aria-controls="dt_basic" rowspan="1" colspan="1" aria-sort="ascending"
              aria-label="ID: activate to sort column ascending" style="width: 139px;" st-sort="year1">DATE & YEAR</th>
             <th data-hide="phone" class="sorting_asc" tabindex="0" aria-controls="dt_basic" rowspan="1" colspan="1" aria-sort="ascending"
              aria-label="ID: activate to sort column ascending" style="width: 139px;" st-sort="amount">AMOUNT</th>
             <th class="width_5">Action</th>
            </tr>
            <tr>
             <th>
              <input st-search="loadingdate" placeholder="loadingdate" class="input-sm form-control" type="search" />
             </th>
             <th>
              <input st-search="totalweight" placeholder="totalweight" class="input-sm form-control" type="search" />
             </th>
             <th></th>
            </tr>
           </thead>
           <tbody ng-repeat="objcolection in displayedCollection1">
            <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
             <td>{{objcolection.loadingdate}}</td>
             <td>{{objcolection.totalweight}}</td>
             <td class="td-actions">
              <span class="edit-button" data-ng-click="setEditId(objTranslationItem,objTranslationItem.standardCodeId)" id="editRowBtn{{objTranslationItem.standardCodeId}}"
               tooltip="Edit Row">
               <i class="fa fa-pencil"></i>
              </span>
              <span class="delete-button" data-ng-click="deleteRow(objTranslationItem.codeStandardId,$index)" tooltip="Delete Row">
               <i class="fa fa-trash-o"></i>
              </span>
             </td>
            </tr>
           </tbody>
          </table>
         </div>
         </tab> <tab heading="Payments">
         <div st-table="displayedCollection3" st-safe-src="rowCollection3">
          <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info"
           style="width: 100%;">
           <thead>
            <tr role="row">
             <th data-hide="phone" class="sorting_asc" tabindex="0" aria-controls="dt_basic" rowspan="1" colspan="1" aria-sort="ascending"
              aria-label="ID: activate to sort column ascending" style="width: 39px;" st-sort="invoices">INVOICES</th>
             <th data-class="expand" class="sorting" tabindex="0" aria-controls="dt_basic" rowspan="1" colspan="1" aria-label=" Name: activate to sort column ascending"
              style="width: 99px;" st-sort="credit">
              <i class="fa fa-fw fa-user text-muted hidden-md hidden-sm hidden-xs"></i>
              CREDIT
             </th>
             <th data-hide="phone" class="sorting" tabindex="0" aria-controls="dt_basic" rowspan="1" colspan="1" aria-label=" Phone: activate to sort column ascending"
              style="width: 149px;" st-sort="totalamount">
              <i class="fa fa-fw fa-phone text-muted hidden-md hidden-sm hidden-xs"></i>
              TOTAL AMOUNT
             </th>
             <th class="width_5">Action</th>
            </tr>
            <tr>
             <th>
              <input st-search="invoiceno" placeholder="invoiceno" class="input-sm form-control" type="search" />
             </th>
             <th>
              <input st-search="paymentamount" placeholder="paymentamount" class="input-sm form-control" type="search" />
             </th>
             <th>
              <input st-search="credit" placeholder="credit" class="input-sm form-control" type="search" />
             </th>
             <th></th>
            </tr>
           </thead>
           <tbody ng-repeat="objTranslationIt in displayedCollection3">
            <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
             <td>{{objTranslationIt.invoiceno}}</td>
             <td>{{objTranslationIt.paymentamount}}</td>
             <td>{{objTranslationIt.credit}}</td>
             <td class="td-actions">
              <span class="edit-button" data-ng-click="setEditId(objTranslationItem,objTranslationItem.standardCodeId)" id="editRowBtn{{objTranslationItem.standardCodeId}}"
               tooltip="Edit Row">
               <i class="fa fa-pencil"></i>
              </span>
              <span class="delete-button" data-ng-click="deleteRow(objTranslationItem.codeStandardId,$index)" tooltip="Delete Row">
               <i class="fa fa-trash-o"></i>
              </span>
             </td>
            </tr>
           </tbody>
          </table>
         </div>
         </tab> </tabset>
         <div class="dt-toolbar-footer">
          <div class="col-sm-6 col-xs-12 hidden-xs"></div>
          <div class="col-xs-12 col-sm-6">
           <div class="dataTables_paginate paging_simple_numbers" id="dt_basic_paginate">
            <div st-pagination="" st-items-by-page="itemsByPage" st-template="pagination.custom.html" style="display: inline;; float: right;"></div>
           </div>
          </div>
         </div>
        </div>
       </div>
      </div>
     </div>
    </div>
   </article>
  </div>
 </section>
</div>