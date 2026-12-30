<div class="wrapper-md">
<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
<%@include file="/views/layout/panel-header.jsp"%>
  <input type="hidden" value="${form_code}" id="form_code_id" />
  <div class="panel-body float-left padding-0">
  
    <div class="table-responsive " style="border:0px solid red">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border:0px solid Red" style="border:0px solid red">
     <thead class="dataTables-Main-Head">
      <tr>
        <th class="width_1" style="border:0px solid Red">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </th>
        
         <th class="sorting " st-sort="inCode">Invoice Code</th>
       <th class="sorting " st-sort="docNo">Document No</th>
      <th class="sorting " st-sort="inDate">Invoice Date</th>
      <th class="sorting " st-sort="orderCode">Order Code</th>
      <th class="sorting " st-sort="vessel">Vessel</th>
     
      <th class="sorting " st-sort="delPort">Delivery Port</th>
       <th class="sorting " st-sort="delDate">Delivery Date</th>
    
        </tr>
     </thead>
      <tbody>
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in displayedCollection" class="lpo_cls">
      <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td>
    
           <td class="sorting width_10">
       <a href="#/purchase/list/view/{{objTranslationItem.inCode}}">
         <span tooltip="{{objTranslationItem.inCode}}" class="tool-tip-span font-blue">{{objTranslationItem.inCode}}</span>
        </a>
       </td>
        
          <td class="sorting width_10">{{objTranslationItem.docNo}}</td>
          <td class="sorting width_10">{{objTranslationItem.inDate}}</td>
          <td class="sorting width_10">{{objTranslationItem.orderCode}}</td>
          <td class="sorting width_10">{{objTranslationItem.vessel}}</td>
          <td class="sorting width_10">{{objTranslationItem.delPort}}</td>
          <td class="sorting width_10">{{objTranslationItem.delDate}}</td>
       </tr>
       <tr x-ng-show="showEmptyLabel">
       <td colspan="6">No Records Found</td>
      </tr>
       </tbody>
    </table>
     <footer class="panel-footer">
      
  
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
    </div>
  
  </div>
  </div>
  </div>



