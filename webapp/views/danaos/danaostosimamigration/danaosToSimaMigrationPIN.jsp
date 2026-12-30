<div class="wrapper-md">
 <div class="panel panel-default panel-default-form"
  st-table="displayedCollection" st-safe-src="rowCollection">
   <%@include file="/views/layout/panel-header-form.jsp"%>  
  <div class="panel-body">
   <!--  div divide-->
   <div class="row" style="border: 0px solid Red">
    <div class=" col-lg-12" style="border: 0px solid Red">
     <!--  First column -->
     <div class="col-lg-4" style="border: 0px solid green">
      <!-- P.O Number -->
      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5"
        style="border: 0px solid Red; text-align: right">
        <label class="control-label bold"
         style="border: 0px solid Red; text-align: right">
         Invoice Code </label>
       </div>
       <div style="float: left; margin-top: 1px;">


        {{purchaseData.inCode}}</div>
      </div>
      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5"
        style="border: 0px solid Red; text-align: right; clear: both">
        <label class="control-label bold"
         style="border: 0px solid Red; text-align: right">
         Danaos Invoice Date </label>
       </div>
       <div style="float: left; margin-top: 0px;">
        {{purchaseData.inDate}}</div>
      </div>


      <!--Vessel -->

      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5"
        style="border: 0px solid Red; text-align: right; clear: both">
        <label class="control-label bold"
         style="border: 0px solid Red; text-align: right">
         Vessel </label>
       </div>
       <div style="float: left; margin-top: 0px;">


        {{purchaseData.vessel}}</div>
      </div>

      <!--Delivery Port -->
      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5"
        style="border: 0px solid Red; text-align: right; clear: both">
        <label class="control-label bold"
         style="border: 0px solid Red; text-align: right">
         Department </label>
       </div>
       <div style="float: left; margin-top: 1px;">

        {{purchaseData.department1}}</div>
      </div>
      <!--Estimated Delivery Date -->
      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5"
        style="border: 0px solid Red; text-align: right; clear: both">
        <label class="control-label bold"
         style="border: 0px solid Red; text-align: right">
         Supplier </label>
       </div>
       <div style="float: left; margin-top: 1px;">

        {{purchaseData.supplier}}</div>
      </div>

     </div>


     <!--  2nd column -->
     <div class="col-lg-4" style="border: 0px solid green">

<div class="form-group">
       <label for="inputPassword" class="control-label col-md-5 text-right bold">Invoice Date <span style="color: red;">*</span></label>
       <div class="col-md-6">
        <div class="input-group input-append date" id="dsm_migratedPINDate">
         <input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy" ng-model="purchaseData.migratedPINDate" name="migratedPINDate" id="migratedPINDate"
          validation="required" friendly-name="LPO Date"> <span class="input-group-addon add-on"> <span class="glyphicon glyphicon-calendar"></span>
         </span>
        </div>
       </div>
      </div>

      <!-- Payment Terms -->
      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5"
        style="border: 0px solid Red; text-align: right; clear: both">
        <label class="control-label bold"
         style="border: 0px solid Red; text-align: right">
         Requisition Code </label>
       </div>
       <div style="float: left; margin-top: 1px;">

        {{purchaseData.reqCode}}</div>
      </div>
      

      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5"
        style="border: 0px solid Red; text-align: right; clear: both">
        <label class="control-label bold"
         style="border: 0px solid Red; text-align: right"> Order
         Code </label>
       </div>
       <div style="float: left; margin-top: 1px;">


        {{purchaseData.orderCode}}</div>
      </div>


      <!-- Vendor -->

      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5"
        style="border: 0px solid Red; text-align: right; clear: both">
        <label class="control-label bold"
         style="border: 0px solid Red; text-align: right"> Ship
         Requisition </label>
       </div>
       <div style="float: left; margin-top: 1px;">
        {{purchaseData.shipReq}}</div>
      </div>
      <!--Vendor Address -->
      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5"
        style="border: 0px solid Red; text-align: right; clear: both">
        <label class="control-label bold"
         style="border: 0px solid Red; text-align: right">
         Delivery Port </label>
       </div>
       <div style="float: left; margin-top: 1px;">
        {{purchaseData.delPort}}</div>
      </div>
     </div>

     <!--  3rd column -->
     <div class="col-lg-4" style="border: 0px solid green">
      <!-- Your Reference-->
      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5"
        style="border: 0px solid Red; text-align: right; clear: both">
        <label class="control-label bold"
         style="border: 0px solid Red; text-align: right">
         Delivery Date </label>
       </div>
       <div style="float: left; margin-top: 1px;">

        {{purchaseData.delDate}}</div>
      </div>
      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5"
        style="border: 0px solid Red; text-align: right; clear: both">
        <label class="control-label bold"
         style="border: 0px solid Red; text-align: right">
         Currency </label>
       </div>
       <div style="float: left; margin-top: 1px;">

        {{purchaseData.currency}}</div>
      </div>

      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5"
        style="border: 0px solid Red; text-align: right; clear: both">
        <label class="control-label bold"
         style="border: 0px solid Red; text-align: right"> Rate

        </label>
       </div>
       <div style="float: left; margin-top: 1px;">

        {{purchaseData.exchangeRate}}</div>
      </div>      
                       <div class="form-group" style="border: 0px solid Red">
                        <div class="col-md-5"
                         style="border: 0px solid Red; text-align: right; clear: both">
                         <label class="control-label bold"
                          style="border: 0px solid Red; text-align: right"> Reference                 
                         </label>
                        </div>
                        <div style="float: left; margin-top: 1px;">
                  <input type="text" class="form-control input-sm" data-ng-model="purchaseData.referenceCode" />
                       </div>
                       </div>
     
     </div>
    </div>
   </div>
            <div class="row" style="border: 0px solid Red">
                     <div class="table-responsive " style="border: 0px solid red">
                      <table
                       class="table table-striped b-t b-light table-hover dataTable no-footer"
                       style="border: 0px solid Red" style="border:0px solid red">
                       <thead class="dataTables-Main-Head">
                        <tr>
                         <th st-sort="item">Item Ref.Code</th>
                         <th st-sort="product">Product Description</th>
                         <th st-sort="deliveryQuantity">Delivery Qty/Packing</th>
                         <th st-sort="invoiceQuantity">Invoice Qty/Packing</th>
                         <th st-sort="discountPercent">Discount % </th>                                 
                         <th st-sort="unitPrice">Unit Price</th>
                           <th st-sort="amount">Amount </th>
                 
                         
                       </thead>
                       <tbody>
                        <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
                         ng-repeat="objItem in displayedCollection" class="lpo_cls">
                         <td class="sorting width_15">{{objItem.item}}</td>
                         <td class="sorting width_28">{{objItem.product}}</td>
                         <td class="sorting width_13 text-right">{{objItem.deliveryQuantity}}</td>
                         <td class="sorting width_15 text-right">{{objItem.invoiceQuantity}}</td>
                         <td class="sorting width_13 text-right">{{objItem.discountPercent}}</td>
                         <td class="sorting width_13 text-right">{{objItem.unitPrice}}</td>
                         <td class="sorting width_13 text-right">{{objItem.amount | number:3}}</td>        
                        </tr>
                 
                       </tbody>
                      </table>
                      <table class="table table-striped b-t b-light  dataTable no-footer"  class="lpo_cls"
                       style="border-top: 1px solid #ccc" style="border:0px solid red">
                       <tr>
                        <td colspan=6><hr>
                        </td>
                       </tr>
                         <tr>
                        <td class=" width_15"></td>
                        <td class=" width_28"></td>
                        <td class=" width_13"></td>
                        <td class=" width_15"></td>                       
                        <td colspan="2" class="  text-right bold">Total Amount</td>
                        <td class="sorting width_13 text-right bold">{{purchaseData.purTotal | number:3}}</td>
                        </tr>
                        <tr>
                        <td class=" width_15"></td>
                        <td class=" width_28"></td>
                        <td class=" width_13"></td>
                        <td class=" width_15"></td>
                        <td colspan="2" class=" text-right bold">Total Discount Amount</td>
                        <td class="width_13 text-right bold">{{purchaseData.totalDiscount | number:3}}</td>
                        </tr>
                        <tr>
                         <td class=" width_15"></td>
                         <td class=" width_28"></td>
                         <td class=" width_13"></td>
                         <td class=" width_15"></td>
                         <td colspan="2" class="  text-right bold">Total Net Amount</td>
                         <td class=" width_13 text-right bold">{{purchaseData.netTotal | number:3}}</td>
                        </tr>
                       </table>
                      </div>
                     </div>   
            <div class="row">
              <div class="col-sm-12 col-md-12 col-lg-12">
                  <div class="content">
                    <div class="form-actions">
                 <div class="row">
                  <div class="col-md-12">   
                   <security:authorize access="hasRole('${form_code}_${add}')">
                      <button class="btn btn-success" ng-click="saveDanaosToSimaMigrateInvoice()" type="button">
                             <i class="fa fa-save"></i> Migrate PIN
                      </button>
                    </security:authorize>          
                   <button class="btn btn-danger" type="reset"
                    class="btn btn-success" ng-click="cancel()">
                    <i class="fa fa-close"></i> Cancel
                   </button>
                  </div>
                 </div>
                </div><!-- /form-actions -->
               </div>
             </div> 
             </div>
  </div>
  </div>
</div>